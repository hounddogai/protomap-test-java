package com.acme.finance.spendctl.receipt.plan;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal receipt plans by code. */
public interface SeasonalReceiptPlanStore {
    Optional<SeasonalReceiptPlan> find(String code);

    void save(SeasonalReceiptPlan item);

    boolean remove(String code);

    List<SeasonalReceiptPlan> list();
}
