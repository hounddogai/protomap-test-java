package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price bundles by code. */
public interface StandalonePriceBundleStore {
    Optional<StandalonePriceBundle> find(String code);

    void save(StandalonePriceBundle item);

    boolean remove(String code);

    List<StandalonePriceBundle> list();
}
