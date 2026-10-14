package com.acme.finance.taxops.taxreturn.window;

import java.util.List;
import java.util.Optional;

/** Keeps tax return windows by code. */
public interface TaxReturnWindowStore {
    Optional<TaxReturnWindow> find(String code);

    void save(TaxReturnWindow item);

    boolean remove(String code);

    List<TaxReturnWindow> list();
}
