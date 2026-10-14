package com.acme.finance.closeops.accrual.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps accrual records by code. */
public interface AccrualRecordStore {
    Optional<AccrualRecord> find(String code);

    void save(AccrualRecord item);

    boolean remove(String code);

    List<AccrualRecord> list();
}
