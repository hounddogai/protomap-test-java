package com.acme.finance.spendctl.vendorspend.window;

import java.util.List;
import java.util.Optional;

/** Keeps batched vendor spend schedules by code. */
public interface BatchedVendorSpendScheduleStore {
    Optional<BatchedVendorSpendSchedule> find(String code);

    void save(BatchedVendorSpendSchedule item);

    boolean remove(String code);

    List<BatchedVendorSpendSchedule> list();
}
