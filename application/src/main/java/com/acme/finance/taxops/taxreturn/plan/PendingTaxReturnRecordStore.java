package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax return records by code. */
public interface PendingTaxReturnRecordStore {
    Optional<PendingTaxReturnRecord> find(String code);

    void save(PendingTaxReturnRecord item);

    boolean remove(String code);

    List<PendingTaxReturnRecord> list();
}
