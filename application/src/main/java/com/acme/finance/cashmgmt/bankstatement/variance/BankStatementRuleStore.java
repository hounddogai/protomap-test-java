package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement rules by code. */
public interface BankStatementRuleStore {
    Optional<BankStatementRule> find(String code);

    void save(BankStatementRule item);

    boolean remove(String code);

    List<BankStatementRule> list();
}
