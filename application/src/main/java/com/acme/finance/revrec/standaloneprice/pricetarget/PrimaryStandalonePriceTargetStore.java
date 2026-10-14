package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;
import java.util.Optional;

/** Keeps primary standalone price targets by code. */
public interface PrimaryStandalonePriceTargetStore {
    Optional<PrimaryStandalonePriceTarget> find(String code);

    void save(PrimaryStandalonePriceTarget item);

    boolean remove(String code);

    List<PrimaryStandalonePriceTarget> list();
}
