package com.acme.finance.fpna.driver.rule;

import java.util.List;
import java.util.Optional;

/** Keeps tiered driver baselines by code. */
public interface TieredDriverBaselineStore {
    Optional<TieredDriverBaseline> find(String code);

    void save(TieredDriverBaseline item);

    boolean remove(String code);

    List<TieredDriverBaseline> list();
}
