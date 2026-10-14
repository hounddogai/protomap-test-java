package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement audits by code. */
public interface BankStatementAuditStore {
    Optional<BankStatementAudit> find(String code);

    void save(BankStatementAudit item);

    boolean remove(String code);

    List<BankStatementAudit> list();
}
