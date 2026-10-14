package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission checkpoints by code. */
public interface SubmissionCheckpointStore {
    Optional<SubmissionCheckpoint> find(String code);

    void save(SubmissionCheckpoint item);

    boolean remove(String code);

    List<SubmissionCheckpoint> list();
}
