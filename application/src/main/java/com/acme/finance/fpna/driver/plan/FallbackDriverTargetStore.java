package com.acme.finance.fpna.driver.plan;

import java.util.List;
import java.util.Optional;

/** Keeps fallback driver targets by code. */
public interface FallbackDriverTargetStore {
    Optional<FallbackDriverTarget> find(String code);

    void save(FallbackDriverTarget item);

    boolean remove(String code);

    List<FallbackDriverTarget> list();
}
