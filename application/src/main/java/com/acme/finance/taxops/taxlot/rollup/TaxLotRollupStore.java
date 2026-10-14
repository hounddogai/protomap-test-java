package com.acme.finance.taxops.taxlot.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot rollups by code. */
public interface TaxLotRollupStore {
    Optional<TaxLotRollup> find(String code);

    void save(TaxLotRollup item);

    boolean remove(String code);

    List<TaxLotRollup> list();
}
