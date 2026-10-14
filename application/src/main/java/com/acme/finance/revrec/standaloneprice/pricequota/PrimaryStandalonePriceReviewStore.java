package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.List;
import java.util.Optional;

/** Keeps primary standalone price reviews by code. */
public interface PrimaryStandalonePriceReviewStore {
    Optional<PrimaryStandalonePriceReview> find(String code);

    void save(PrimaryStandalonePriceReview item);

    boolean remove(String code);

    List<PrimaryStandalonePriceReview> list();
}
