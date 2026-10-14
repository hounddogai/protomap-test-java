package com.acme.finance.fpna.driver.driverrule;

import java.util.List;
import java.util.Optional;

/** Keeps fallback driver baselines by code. */
public interface FallbackDriverBaselineStore {
    Optional<FallbackDriverBaseline> find(String code);

    void save(FallbackDriverBaseline item);

    boolean remove(String code);

    List<FallbackDriverBaseline> list();
}
