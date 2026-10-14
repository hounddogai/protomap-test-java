package com.acme.finance.regreport.submission.request;

import java.util.List;
import java.util.Optional;

/** Keeps submission requests by code. */
public interface SubmissionRequestStore {
    Optional<SubmissionRequest> find(String code);

    void save(SubmissionRequest item);

    boolean remove(String code);

    List<SubmissionRequest> list();
}
