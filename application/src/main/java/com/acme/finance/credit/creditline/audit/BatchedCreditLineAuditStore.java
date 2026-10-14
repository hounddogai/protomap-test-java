package com.acme.finance.credit.creditline.audit;

import java.util.List;
import java.util.Optional;

/** Keeps batched credit line audits by code. */
public interface BatchedCreditLineAuditStore {
    Optional<BatchedCreditLineAudit> find(String code);

    void save(BatchedCreditLineAudit item);

    boolean remove(String code);

    List<BatchedCreditLineAudit> list();
}
