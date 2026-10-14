package com.acme.finance.regreport.submission.target;

import java.util.List;
import java.util.Optional;

/** Keeps submission targets by code. */
public interface SubmissionTargetStore {
    Optional<SubmissionTarget> find(String code);

    void save(SubmissionTarget item);

    boolean remove(String code);

    List<SubmissionTarget> list();
}
