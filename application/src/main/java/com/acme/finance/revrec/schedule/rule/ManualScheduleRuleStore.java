package com.acme.finance.revrec.schedule.rule;

import java.util.List;
import java.util.Optional;

/** Keeps manual schedule rules by code. */
public interface ManualScheduleRuleStore {
    Optional<ManualScheduleRule> find(String code);

    void save(ManualScheduleRule item);

    boolean remove(String code);

    List<ManualScheduleRule> list();
}
