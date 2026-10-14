package com.acme.finance.regreport.submission.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fallback submission overrides by code. */
public interface FallbackSubmissionOverrideStore {
    Optional<FallbackSubmissionOverride> find(String code);

    void save(FallbackSubmissionOverride item);

    boolean remove(String code);

    List<FallbackSubmissionOverride> list();
}
