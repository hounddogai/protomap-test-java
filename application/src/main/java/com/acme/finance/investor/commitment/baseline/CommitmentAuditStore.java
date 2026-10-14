package com.acme.finance.investor.commitment.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps commitment audits by code. */
public interface CommitmentAuditStore {
    Optional<CommitmentAudit> find(String code);

    void save(CommitmentAudit item);

    boolean remove(String code);

    List<CommitmentAudit> list();
}
