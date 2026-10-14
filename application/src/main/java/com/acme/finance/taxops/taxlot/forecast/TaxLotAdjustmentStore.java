package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot adjustments by code. */
public interface TaxLotAdjustmentStore {
    Optional<TaxLotAdjustment> find(String code);

    void save(TaxLotAdjustment item);

    boolean remove(String code);

    List<TaxLotAdjustment> list();
}
