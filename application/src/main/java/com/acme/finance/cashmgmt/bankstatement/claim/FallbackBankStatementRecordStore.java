package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.List;
import java.util.Optional;

/** Keeps fallback bank statement records by code. */
public interface FallbackBankStatementRecordStore {
    Optional<FallbackBankStatementRecord> find(String code);

    void save(FallbackBankStatementRecord item);

    boolean remove(String code);

    List<FallbackBankStatementRecord> list();
}
