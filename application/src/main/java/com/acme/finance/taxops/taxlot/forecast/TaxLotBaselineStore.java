package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot baselines by code. */
public interface TaxLotBaselineStore {
    Optional<TaxLotBaseline> find(String code);

    void save(TaxLotBaseline item);

    boolean remove(String code);

    List<TaxLotBaseline> list();
}
