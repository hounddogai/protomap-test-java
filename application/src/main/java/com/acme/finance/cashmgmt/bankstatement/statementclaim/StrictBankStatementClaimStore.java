package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.List;
import java.util.Optional;

/** Keeps strict bank statement claims by code. */
public interface StrictBankStatementClaimStore {
    Optional<StrictBankStatementClaim> find(String code);

    void save(StrictBankStatementClaim item);

    boolean remove(String code);

    List<StrictBankStatementClaim> list();
}
