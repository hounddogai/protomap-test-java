package com.acme.finance.investor.commitment.audit;

import java.util.List;
import java.util.Optional;

/** Keeps default commitment audits by code. */
public interface DefaultCommitmentAuditStore {
    Optional<DefaultCommitmentAudit> find(String code);

    void save(DefaultCommitmentAudit item);

    boolean remove(String code);

    List<DefaultCommitmentAudit> list();
}
