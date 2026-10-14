package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;
import java.util.Optional;

/** Keeps global standalone price slots by code. */
public interface GlobalStandalonePriceSlotStore {
    Optional<GlobalStandalonePriceSlot> find(String code);

    void save(GlobalStandalonePriceSlot item);

    boolean remove(String code);

    List<GlobalStandalonePriceSlot> list();
}
