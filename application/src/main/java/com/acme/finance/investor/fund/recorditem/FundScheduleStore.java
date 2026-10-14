package com.acme.finance.investor.fund.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps fund schedules by code. */
public interface FundScheduleStore {
    Optional<FundSchedule> find(String code);

    void save(FundSchedule item);

    boolean remove(String code);

    List<FundSchedule> list();
}
