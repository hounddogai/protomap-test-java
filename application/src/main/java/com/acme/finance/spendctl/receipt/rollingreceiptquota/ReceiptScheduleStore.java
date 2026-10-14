package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.List;
import java.util.Optional;

/** Keeps receipt schedules by code. */
public interface ReceiptScheduleStore {
    Optional<ReceiptSchedule> find(String code);

    void save(ReceiptSchedule item);

    boolean remove(String code);

    List<ReceiptSchedule> list();
}
