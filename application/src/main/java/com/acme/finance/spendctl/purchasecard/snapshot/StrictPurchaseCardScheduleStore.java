package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps strict purchase card schedules by code. */
public interface StrictPurchaseCardScheduleStore {
    Optional<StrictPurchaseCardSchedule> find(String code);

    void save(StrictPurchaseCardSchedule item);

    boolean remove(String code);

    List<StrictPurchaseCardSchedule> list();
}
