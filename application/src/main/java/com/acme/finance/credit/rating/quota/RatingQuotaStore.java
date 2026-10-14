package com.acme.finance.credit.rating.quota;

import java.util.List;
import java.util.Optional;

/** Keeps rating quotas by code. */
public interface RatingQuotaStore {
    Optional<RatingQuota> find(String code);

    void save(RatingQuota item);

    boolean remove(String code);

    List<RatingQuota> list();
}
