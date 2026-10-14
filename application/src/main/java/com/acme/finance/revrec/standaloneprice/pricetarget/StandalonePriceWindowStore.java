package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price windows by code. */
public interface StandalonePriceWindowStore {
    Optional<StandalonePriceWindow> find(String code);

    void save(StandalonePriceWindow item);

    boolean remove(String code);

    List<StandalonePriceWindow> list();
}
