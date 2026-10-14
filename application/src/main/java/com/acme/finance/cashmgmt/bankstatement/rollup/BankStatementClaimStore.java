package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement claims by code. */
public interface BankStatementClaimStore {
    Optional<BankStatementClaim> find(String code);

    void save(BankStatementClaim item);

    boolean remove(String code);

    List<BankStatementClaim> list();
}
