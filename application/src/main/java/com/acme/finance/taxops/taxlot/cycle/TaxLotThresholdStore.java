package com.acme.finance.taxops.taxlot.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot thresholds by code. */
public interface TaxLotThresholdStore {
    Optional<TaxLotThreshold> find(String code);

    void save(TaxLotThreshold item);

    boolean remove(String code);

    List<TaxLotThreshold> list();
}
