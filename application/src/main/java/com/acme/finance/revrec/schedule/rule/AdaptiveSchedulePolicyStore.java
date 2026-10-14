package com.acme.finance.revrec.schedule.rule;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive schedule policies by code. */
public interface AdaptiveSchedulePolicyStore {
    Optional<AdaptiveSchedulePolicy> find(String code);

    void save(AdaptiveSchedulePolicy item);

    boolean remove(String code);

    List<AdaptiveSchedulePolicy> list();
}
