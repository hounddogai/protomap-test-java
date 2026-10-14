package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal schedule notices by code. */
public interface SeasonalScheduleNoticeStore {
    Optional<SeasonalScheduleNotice> find(String code);

    void save(SeasonalScheduleNotice item);

    boolean remove(String code);

    List<SeasonalScheduleNotice> list();
}
