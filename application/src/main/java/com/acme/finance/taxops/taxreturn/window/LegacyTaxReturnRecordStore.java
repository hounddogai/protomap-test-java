package com.acme.finance.taxops.taxreturn.window;

import java.util.List;
import java.util.Optional;

/** Keeps legacy tax return records by code. */
public interface LegacyTaxReturnRecordStore {
    Optional<LegacyTaxReturnRecord> find(String code);

    void save(LegacyTaxReturnRecord item);

    boolean remove(String code);

    List<LegacyTaxReturnRecord> list();
}
