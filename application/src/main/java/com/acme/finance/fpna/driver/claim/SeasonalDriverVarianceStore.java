package com.acme.finance.fpna.driver.claim;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal driver variances by code. */
public interface SeasonalDriverVarianceStore {
    Optional<SeasonalDriverVariance> find(String code);

    void save(SeasonalDriverVariance item);

    boolean remove(String code);

    List<SeasonalDriverVariance> list();
}
