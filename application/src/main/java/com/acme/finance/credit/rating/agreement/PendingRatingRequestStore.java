package com.acme.finance.credit.rating.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps pending rating requests by code. */
public interface PendingRatingRequestStore {
    Optional<PendingRatingRequest> find(String code);

    void save(PendingRatingRequest item);

    boolean remove(String code);

    List<PendingRatingRequest> list();
}
