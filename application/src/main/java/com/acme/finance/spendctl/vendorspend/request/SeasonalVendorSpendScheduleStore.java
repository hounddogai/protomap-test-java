package com.acme.finance.spendctl.vendorspend.request;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal vendor spend schedules by code. */
public interface SeasonalVendorSpendScheduleStore {
    Optional<SeasonalVendorSpendSchedule> find(String code);

    void save(SeasonalVendorSpendSchedule item);

    boolean remove(String code);

    List<SeasonalVendorSpendSchedule> list();
}
