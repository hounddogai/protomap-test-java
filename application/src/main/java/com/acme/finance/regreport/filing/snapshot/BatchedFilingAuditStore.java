package com.acme.finance.regreport.filing.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps batched filing audits by code. */
public interface BatchedFilingAuditStore {
    Optional<BatchedFilingAudit> find(String code);

    void save(BatchedFilingAudit item);

    boolean remove(String code);

    List<BatchedFilingAudit> list();
}
