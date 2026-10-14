package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps capped standalone price claims by code. */
public interface CappedStandalonePriceClaimStore {
    Optional<CappedStandalonePriceClaim> find(String code);

    void save(CappedStandalonePriceClaim item);

    boolean remove(String code);

    List<CappedStandalonePriceClaim> list();
}
