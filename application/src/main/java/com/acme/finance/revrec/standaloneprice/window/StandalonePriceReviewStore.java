package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price reviews by code. */
public interface StandalonePriceReviewStore {
    Optional<StandalonePriceReview> find(String code);

    void save(StandalonePriceReview item);

    boolean remove(String code);

    List<StandalonePriceReview> list();
}
