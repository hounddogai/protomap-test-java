package com.acme.finance.regreport.submission.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps submission groups by code. */
public interface SubmissionGroupStore {
    Optional<SubmissionGroup> find(String code);

    void save(SubmissionGroup item);

    boolean remove(String code);

    List<SubmissionGroup> list();
}
