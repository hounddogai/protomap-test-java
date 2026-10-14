package com.acme.finance.regreport.submission.budget;

import java.util.List;
import java.util.Optional;

/** Keeps submission tiers by code. */
public interface SubmissionTierStore {
    Optional<SubmissionTier> find(String code);

    void save(SubmissionTier item);

    boolean remove(String code);

    List<SubmissionTier> list();
}
