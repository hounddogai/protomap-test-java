package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled tax return records by code. */
public interface ScheduledTaxReturnRecordStore {
    Optional<ScheduledTaxReturnRecord> find(String code);

    void save(ScheduledTaxReturnRecord item);

    boolean remove(String code);

    List<ScheduledTaxReturnRecord> list();
}
