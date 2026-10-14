package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot records by code. */
public interface TaxLotRecordStore {
    Optional<TaxLotRecord> find(String code);

    void save(TaxLotRecord item);

    boolean remove(String code);

    List<TaxLotRecord> list();
}
