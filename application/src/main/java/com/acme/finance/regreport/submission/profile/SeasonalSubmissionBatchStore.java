package com.acme.finance.regreport.submission.profile;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal submission batches by code. */
public interface SeasonalSubmissionBatchStore {
    Optional<SeasonalSubmissionBatch> find(String code);

    void save(SeasonalSubmissionBatch item);

    boolean remove(String code);

    List<SeasonalSubmissionBatch> list();
}
