package com.acme.finance.taxops.taxlot.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot bundles by code. */
public interface TaxLotBundleStore {
    Optional<TaxLotBundle> find(String code);

    void save(TaxLotBundle item);

    boolean remove(String code);

    List<TaxLotBundle> list();
}
