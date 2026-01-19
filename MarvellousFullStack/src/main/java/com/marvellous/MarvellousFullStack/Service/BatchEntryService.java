package com.marvellous.MarvellousFullStack.Service;

import com.marvellous.MarvellousFullStack.Entity.BatchEntry;
import com.marvellous.MarvellousFullStack.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    //c: create POST
    public void savaEntry(BatchEntry batchEntry)
    {
        batchEntryRepository.save(batchEntry);
    }

    public List<BatchEntry> getAll()      //list  is the super classs of aray he BatchEntry madhe sagla data anun denar aahet

    {
        return batchEntryRepository.findAll();
    }
    public Optional<BatchEntry> findById(ObjectId id)

    {
        return batchEntryRepository.findById(id);
    }
    public void deleteById(ObjectId id)

    {
        batchEntryRepository.deleteById(id);
    }
}
