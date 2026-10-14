package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;
import java.util.Optional;

/** Keeps primary standalone price scores by code. */
public interface PrimaryStandalonePriceScoreStore {
    Optional<PrimaryStandalonePriceScore> find(String code);

    void save(PrimaryStandalonePriceScore item);

    boolean remove(String code);

    List<PrimaryStandalonePriceScore> list();
}
