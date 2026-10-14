package com.acme.finance.revrec.schedule.claim;

import java.util.List;
import java.util.Optional;

/** Keeps default schedule variances by code. */
public interface DefaultScheduleVarianceStore {
    Optional<DefaultScheduleVariance> find(String code);

    void save(DefaultScheduleVariance item);

    boolean remove(String code);

    List<DefaultScheduleVariance> list();
}
