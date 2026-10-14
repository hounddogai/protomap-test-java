package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps rolling standalone price scores by code. */
public interface RollingStandalonePriceScoreStore {
    Optional<RollingStandalonePriceScore> find(String code);

    void save(RollingStandalonePriceScore item);

    boolean remove(String code);

    List<RollingStandalonePriceScore> list();
}
