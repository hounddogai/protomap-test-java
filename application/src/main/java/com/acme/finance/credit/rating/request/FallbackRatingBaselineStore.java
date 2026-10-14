package com.acme.finance.credit.rating.request;

import java.util.List;
import java.util.Optional;

/** Keeps fallback rating baselines by code. */
public interface FallbackRatingBaselineStore {
    Optional<FallbackRatingBaseline> find(String code);

    void save(FallbackRatingBaseline item);

    boolean remove(String code);

    List<FallbackRatingBaseline> list();
}
