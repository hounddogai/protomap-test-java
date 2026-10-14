package com.acme.finance.regreport.submission.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps pending submission overrides by code. */
public interface PendingSubmissionOverrideStore {
    Optional<PendingSubmissionOverride> find(String code);

    void save(PendingSubmissionOverride item);

    boolean remove(String code);

    List<PendingSubmissionOverride> list();
}
