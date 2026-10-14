package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive standalone price windows by code. */
public interface AdaptiveStandalonePriceWindowStore {
    Optional<AdaptiveStandalonePriceWindow> find(String code);

    void save(AdaptiveStandalonePriceWindow item);

    boolean remove(String code);

    List<AdaptiveStandalonePriceWindow> list();
}
