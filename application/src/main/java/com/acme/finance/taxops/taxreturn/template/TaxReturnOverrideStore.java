package com.acme.finance.taxops.taxreturn.template;

import java.util.List;
import java.util.Optional;

/** Keeps tax return overrides by code. */
public interface TaxReturnOverrideStore {
    Optional<TaxReturnOverride> find(String code);

    void save(TaxReturnOverride item);

    boolean remove(String code);

    List<TaxReturnOverride> list();
}
