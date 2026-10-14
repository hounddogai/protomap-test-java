package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;
import java.util.Optional;

/** Keeps pending bank statement claims by code. */
public interface PendingBankStatementClaimStore {
    Optional<PendingBankStatementClaim> find(String code);

    void save(PendingBankStatementClaim item);

    boolean remove(String code);

    List<PendingBankStatementClaim> list();
}
