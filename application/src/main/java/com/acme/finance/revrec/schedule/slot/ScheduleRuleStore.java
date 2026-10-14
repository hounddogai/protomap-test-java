package com.acme.finance.revrec.schedule.slot;

import java.util.List;
import java.util.Optional;

/** Keeps schedule rules by code. */
public interface ScheduleRuleStore {
    Optional<ScheduleRule> find(String code);

    void save(ScheduleRule item);

    boolean remove(String code);

    List<ScheduleRule> list();
}
