package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive bank statement claims by code. */
public interface AdaptiveBankStatementClaimStore {
    Optional<AdaptiveBankStatementClaim> find(String code);

    void save(AdaptiveBankStatementClaim item);

    boolean remove(String code);

    List<AdaptiveBankStatementClaim> list();
}
