package com.acme.finance.regreport.submission.draft;

import java.util.List;
import java.util.Optional;

/** Keeps submission audits by code. */
public interface SubmissionAuditStore {
    Optional<SubmissionAudit> find(String code);

    void save(SubmissionAudit item);

    boolean remove(String code);

    List<SubmissionAudit> list();
}
