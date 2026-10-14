package com.acme.finance.taxops.taxreturn.review;

import java.util.List;
import java.util.Optional;

/** Keeps tax return mappings by code. */
public interface TaxReturnMappingStore {
    Optional<TaxReturnMapping> find(String code);

    void save(TaxReturnMapping item);

    boolean remove(String code);

    List<TaxReturnMapping> list();
}
