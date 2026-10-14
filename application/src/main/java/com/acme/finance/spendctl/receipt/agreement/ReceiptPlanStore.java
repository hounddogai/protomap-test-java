package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps receipt plans by code. */
public interface ReceiptPlanStore {
    Optional<ReceiptPlan> find(String code);

    void save(ReceiptPlan item);

    boolean remove(String code);

    List<ReceiptPlan> list();
}
