package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled bank statement claims by code. */
public interface ScheduledBankStatementClaimStore {
    Optional<ScheduledBankStatementClaim> find(String code);

    void save(ScheduledBankStatementClaim item);

    boolean remove(String code);

    List<ScheduledBankStatementClaim> list();
}
