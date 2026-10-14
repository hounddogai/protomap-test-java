package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;
import java.util.Optional;

/** Keeps legacy bank statement rules by code. */
public interface LegacyBankStatementRuleStore {
    Optional<LegacyBankStatementRule> find(String code);

    void save(LegacyBankStatementRule item);

    boolean remove(String code);

    List<LegacyBankStatementRule> list();
}
