package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price overrides by code. */
public interface StandalonePriceOverrideStore {
    Optional<StandalonePriceOverride> find(String code);

    void save(StandalonePriceOverride item);

    boolean remove(String code);

    List<StandalonePriceOverride> list();
}
