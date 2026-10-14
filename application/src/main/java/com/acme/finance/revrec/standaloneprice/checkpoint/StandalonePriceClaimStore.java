package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price claims by code. */
public interface StandalonePriceClaimStore {
    Optional<StandalonePriceClaim> find(String code);

    void save(StandalonePriceClaim item);

    boolean remove(String code);

    List<StandalonePriceClaim> list();
}
