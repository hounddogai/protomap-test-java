package com.acme.finance.regreport.submission.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps regional submission tiers by code. */
public interface RegionalSubmissionTierStore {
    Optional<RegionalSubmissionTier> find(String code);

    void save(RegionalSubmissionTier item);

    boolean remove(String code);

    List<RegionalSubmissionTier> list();
}
