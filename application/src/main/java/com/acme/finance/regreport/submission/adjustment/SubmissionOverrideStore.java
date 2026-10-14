package com.acme.finance.regreport.submission.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps submission overrides by code. */
public interface SubmissionOverrideStore {
    Optional<SubmissionOverride> find(String code);

    void save(SubmissionOverride item);

    boolean remove(String code);

    List<SubmissionOverride> list();
}
