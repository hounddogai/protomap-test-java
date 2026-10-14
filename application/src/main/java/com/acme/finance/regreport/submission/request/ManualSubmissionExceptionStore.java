package com.acme.finance.regreport.submission.request;

import java.util.List;
import java.util.Optional;

/** Keeps manual submission exceptions by code. */
public interface ManualSubmissionExceptionStore {
    Optional<ManualSubmissionException> find(String code);

    void save(ManualSubmissionException item);

    boolean remove(String code);

    List<ManualSubmissionException> list();
}
