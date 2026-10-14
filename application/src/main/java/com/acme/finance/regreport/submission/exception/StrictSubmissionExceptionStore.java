package com.acme.finance.regreport.submission.exception;

import java.util.List;
import java.util.Optional;

/** Keeps strict submission exceptions by code. */
public interface StrictSubmissionExceptionStore {
    Optional<StrictSubmissionException> find(String code);

    void save(StrictSubmissionException item);

    boolean remove(String code);

    List<StrictSubmissionException> list();
}
