package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card schedules by code. */
public interface PurchaseCardScheduleStore {
    Optional<PurchaseCardSchedule> find(String code);

    void save(PurchaseCardSchedule item);

    boolean remove(String code);

    List<PurchaseCardSchedule> list();
}
