package com.acme.finance.regreport.submission.tier;

import java.util.List;
import java.util.Optional;

/** Keeps submission rollups by code. */
public interface SubmissionRollupStore {
    Optional<SubmissionRollup> find(String code);

    void save(SubmissionRollup item);

    boolean remove(String code);

    List<SubmissionRollup> list();
}
