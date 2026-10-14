package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price templates by code. */
public interface StandalonePriceTemplateStore {
    Optional<StandalonePriceTemplate> find(String code);

    void save(StandalonePriceTemplate item);

    boolean remove(String code);

    List<StandalonePriceTemplate> list();
}
