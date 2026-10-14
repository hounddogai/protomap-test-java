package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement tiers by code. */
public interface BankStatementTierStore {
    Optional<BankStatementTier> find(String code);

    void save(BankStatementTier item);

    boolean remove(String code);

    List<BankStatementTier> list();
}
