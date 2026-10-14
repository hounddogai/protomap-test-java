package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps fallback bank statement requests by code. */
public interface FallbackBankStatementRequestStore {
    Optional<FallbackBankStatementRequest> find(String code);

    void save(FallbackBankStatementRequest item);

    boolean remove(String code);

    List<FallbackBankStatementRequest> list();
}
