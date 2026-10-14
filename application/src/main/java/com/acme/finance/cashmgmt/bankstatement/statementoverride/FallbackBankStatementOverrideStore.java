package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;
import java.util.Optional;

/** Keeps fallback bank statement overrides by code. */
public interface FallbackBankStatementOverrideStore {
    Optional<FallbackBankStatementOverride> find(String code);

    void save(FallbackBankStatementOverride item);

    boolean remove(String code);

    List<FallbackBankStatementOverride> list();
}
