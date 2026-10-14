package com.acme.finance.taxops.taxreturn.summary;

import java.util.List;
import java.util.Optional;

/** Keeps tax return baselines by code. */
public interface TaxReturnBaselineStore {
    Optional<TaxReturnBaseline> find(String code);

    void save(TaxReturnBaseline item);

    boolean remove(String code);

    List<TaxReturnBaseline> list();
}
