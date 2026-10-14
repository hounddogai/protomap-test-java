package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;
import java.util.Optional;

/** Keeps manual standalone price tiers by code. */
public interface ManualStandalonePriceTierStore {
    Optional<ManualStandalonePriceTier> find(String code);

    void save(ManualStandalonePriceTier item);

    boolean remove(String code);

    List<ManualStandalonePriceTier> list();
}
