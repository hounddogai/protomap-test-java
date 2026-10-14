package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps tax return profiles by code. */
public interface TaxReturnProfileStore {
    Optional<TaxReturnProfile> find(String code);

    void save(TaxReturnProfile item);

    boolean remove(String code);

    List<TaxReturnProfile> list();
}
