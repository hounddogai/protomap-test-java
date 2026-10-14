package com.acme.finance.revrec.schedule.notice;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive schedule plans by code. */
public interface AdaptiveSchedulePlanStore {
    Optional<AdaptiveSchedulePlan> find(String code);

    void save(AdaptiveSchedulePlan item);

    boolean remove(String code);

    List<AdaptiveSchedulePlan> list();
}
