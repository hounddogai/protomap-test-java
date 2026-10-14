package com.acme.finance.regreport.submission.tier;

import java.util.List;
import java.util.Optional;

/** Keeps pending submission tiers by code. */
public interface PendingSubmissionTierStore {
    Optional<PendingSubmissionTier> find(String code);

    void save(PendingSubmissionTier item);

    boolean remove(String code);

    List<PendingSubmissionTier> list();
}
