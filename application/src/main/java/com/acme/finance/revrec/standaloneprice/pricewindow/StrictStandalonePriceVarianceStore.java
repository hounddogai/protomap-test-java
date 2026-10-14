package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.List;
import java.util.Optional;

/** Keeps strict standalone price variances by code. */
public interface StrictStandalonePriceVarianceStore {
    Optional<StrictStandalonePriceVariance> find(String code);

    void save(StrictStandalonePriceVariance item);

    boolean remove(String code);

    List<StrictStandalonePriceVariance> list();
}
