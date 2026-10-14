package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive standalone price bundles by code. */
public interface AdaptiveStandalonePriceBundleStore {
    Optional<AdaptiveStandalonePriceBundle> find(String code);

    void save(AdaptiveStandalonePriceBundle item);

    boolean remove(String code);

    List<AdaptiveStandalonePriceBundle> list();
}
