package com.acme.finance.taxops.taxlot.batch;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot rules by code. */
public interface TaxLotRuleStore {
    Optional<TaxLotRule> find(String code);

    void save(TaxLotRule item);

    boolean remove(String code);

    List<TaxLotRule> list();
}
