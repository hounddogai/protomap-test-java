package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps rolling standalone price reviews by code. */
public interface RollingStandalonePriceReviewStore {
    Optional<RollingStandalonePriceReview> find(String code);

    void save(RollingStandalonePriceReview item);

    boolean remove(String code);

    List<RollingStandalonePriceReview> list();
}
