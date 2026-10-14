package com.acme.finance.regreport.submission.profile;

import java.util.List;
import java.util.Optional;

/** Keeps submission profiles by code. */
public interface SubmissionProfileStore {
    Optional<SubmissionProfile> find(String code);

    void save(SubmissionProfile item);

    boolean remove(String code);

    List<SubmissionProfile> list();
}
