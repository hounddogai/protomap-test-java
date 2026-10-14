package com.acme.finance.regreport.submission.metric;

import java.util.List;
import java.util.Optional;

/** Keeps submission agreements by code. */
public interface SubmissionAgreementStore {
    Optional<SubmissionAgreement> find(String code);

    void save(SubmissionAgreement item);

    boolean remove(String code);

    List<SubmissionAgreement> list();
}
