package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive bank statement records by code. */
public interface AdaptiveBankStatementRecordStore {
    Optional<AdaptiveBankStatementRecord> find(String code);

    void save(AdaptiveBankStatementRecord item);

    boolean remove(String code);

    List<AdaptiveBankStatementRecord> list();
}
