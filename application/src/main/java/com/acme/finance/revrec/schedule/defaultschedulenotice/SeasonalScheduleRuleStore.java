package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal schedule rules by code. */
public interface SeasonalScheduleRuleStore {
    Optional<SeasonalScheduleRule> find(String code);

    void save(SeasonalScheduleRule item);

    boolean remove(String code);

    List<SeasonalScheduleRule> list();
}
