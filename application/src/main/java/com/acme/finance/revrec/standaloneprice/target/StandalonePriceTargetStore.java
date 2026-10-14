package com.acme.finance.revrec.standaloneprice.target;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price targets by code. */
public interface StandalonePriceTargetStore {
    Optional<StandalonePriceTarget> find(String code);

    void save(StandalonePriceTarget item);

    boolean remove(String code);

    List<StandalonePriceTarget> list();
}
