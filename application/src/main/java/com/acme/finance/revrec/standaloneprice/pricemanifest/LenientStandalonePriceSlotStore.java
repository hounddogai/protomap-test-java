package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps lenient standalone price slots by code. */
public interface LenientStandalonePriceSlotStore {
    Optional<LenientStandalonePriceSlot> find(String code);

    void save(LenientStandalonePriceSlot item);

    boolean remove(String code);

    List<LenientStandalonePriceSlot> list();
}
