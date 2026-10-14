package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps pending standalone price tiers by code. */
public interface PendingStandalonePriceTierStore {
    Optional<PendingStandalonePriceTier> find(String code);

    void save(PendingStandalonePriceTier item);

    boolean remove(String code);

    List<PendingStandalonePriceTier> list();
}
