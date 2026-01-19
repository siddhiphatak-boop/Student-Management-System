package com.marvellous.MarvellousFullStack.Repository;

import com.marvellous.MarvellousFullStack.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>    // <value,key>==<batchEntry>   mongodb cha class jo aapn extend kela to sagle kam kr
    //krnar mhnje ki create read update delete
{
//
}
