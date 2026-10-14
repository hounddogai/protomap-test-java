package com.acme.finance.regreport.submission.summary;

import java.util.List;
import java.util.Optional;

/** Keeps default submission rollups by code. */
public interface DefaultSubmissionRollupStore {
    Optional<DefaultSubmissionRollup> find(String code);

    void save(DefaultSubmissionRollup item);

    boolean remove(String code);

    List<DefaultSubmissionRollup> list();
}
