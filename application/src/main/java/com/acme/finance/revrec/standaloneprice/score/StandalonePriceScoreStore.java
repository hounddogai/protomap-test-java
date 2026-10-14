package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price scores by code. */
public interface StandalonePriceScoreStore {
    Optional<StandalonePriceScore> find(String code);

    void save(StandalonePriceScore item);

    boolean remove(String code);

    List<StandalonePriceScore> list();
}
