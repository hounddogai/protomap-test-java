package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot targets by code. */
public interface TaxLotTargetStore {
    Optional<TaxLotTarget> find(String code);

    void save(TaxLotTarget item);

    boolean remove(String code);

    List<TaxLotTarget> list();
}
