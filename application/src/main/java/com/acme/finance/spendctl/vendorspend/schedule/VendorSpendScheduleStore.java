package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend schedules by code. */
public interface VendorSpendScheduleStore {
    Optional<VendorSpendSchedule> find(String code);

    void save(VendorSpendSchedule item);

    boolean remove(String code);

    List<VendorSpendSchedule> list();
}
