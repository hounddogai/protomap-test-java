package com.acme.finance.revrec.standaloneprice.rule;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price slots by code. */
public interface StandalonePriceSlotStore {
    Optional<StandalonePriceSlot> find(String code);

    void save(StandalonePriceSlot item);

    boolean remove(String code);

    List<StandalonePriceSlot> list();
}
