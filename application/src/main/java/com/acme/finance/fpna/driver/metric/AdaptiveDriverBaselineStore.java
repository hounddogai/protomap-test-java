package com.acme.finance.fpna.driver.metric;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive driver baselines by code. */
public interface AdaptiveDriverBaselineStore {
    Optional<AdaptiveDriverBaseline> find(String code);

    void save(AdaptiveDriverBaseline item);

    boolean remove(String code);

    List<AdaptiveDriverBaseline> list();
}
