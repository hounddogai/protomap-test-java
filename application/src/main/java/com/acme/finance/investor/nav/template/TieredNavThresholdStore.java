package com.acme.finance.investor.nav.template;

import java.util.List;
import java.util.Optional;

/** Keeps tiered nav thresholds by code. */
public interface TieredNavThresholdStore {
    Optional<TieredNavThreshold> find(String code);

    void save(TieredNavThreshold item);

    boolean remove(String code);

    List<TieredNavThreshold> list();
}
