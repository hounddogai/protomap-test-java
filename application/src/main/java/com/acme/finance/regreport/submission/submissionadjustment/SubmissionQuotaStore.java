package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission quotas by code. */
public interface SubmissionQuotaStore {
    Optional<SubmissionQuota> find(String code);

    void save(SubmissionQuota item);

    boolean remove(String code);

    List<SubmissionQuota> list();
}
