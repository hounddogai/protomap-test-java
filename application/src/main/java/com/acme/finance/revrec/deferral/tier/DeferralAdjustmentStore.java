package com.acme.finance.revrec.deferral.tier;

import java.util.List;
import java.util.Optional;

/** Keeps deferral adjustments by code. */
public interface DeferralAdjustmentStore {
    Optional<DeferralAdjustment> find(String code);

    void save(DeferralAdjustment item);

    boolean remove(String code);

    List<DeferralAdjustment> list();
}
