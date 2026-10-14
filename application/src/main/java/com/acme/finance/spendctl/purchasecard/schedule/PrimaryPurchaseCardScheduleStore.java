package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps primary purchase card schedules by code. */
public interface PrimaryPurchaseCardScheduleStore {
    Optional<PrimaryPurchaseCardSchedule> find(String code);

    void save(PrimaryPurchaseCardSchedule item);

    boolean remove(String code);

    List<PrimaryPurchaseCardSchedule> list();
}
