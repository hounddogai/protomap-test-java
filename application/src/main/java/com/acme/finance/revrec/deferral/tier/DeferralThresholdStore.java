package com.acme.finance.revrec.deferral.tier;

import java.util.List;
import java.util.Optional;

/** Keeps deferral thresholds by code. */
public interface DeferralThresholdStore {
    Optional<DeferralThreshold> find(String code);

    void save(DeferralThreshold item);

    boolean remove(String code);

    List<DeferralThreshold> list();
}
