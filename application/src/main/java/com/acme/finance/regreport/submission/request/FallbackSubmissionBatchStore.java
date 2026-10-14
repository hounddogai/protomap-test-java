package com.acme.finance.regreport.submission.request;

import java.util.List;
import java.util.Optional;

/** Keeps fallback submission batches by code. */
public interface FallbackSubmissionBatchStore {
    Optional<FallbackSubmissionBatch> find(String code);

    void save(FallbackSubmissionBatch item);

    boolean remove(String code);

    List<FallbackSubmissionBatch> list();
}
