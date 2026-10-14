package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps batched standalone price claims by code. */
public interface BatchedStandalonePriceClaimStore {
    Optional<BatchedStandalonePriceClaim> find(String code);

    void save(BatchedStandalonePriceClaim item);

    boolean remove(String code);

    List<BatchedStandalonePriceClaim> list();
}
