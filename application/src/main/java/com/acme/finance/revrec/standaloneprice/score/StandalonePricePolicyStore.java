package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price policies by code. */
public interface StandalonePricePolicyStore {
    Optional<StandalonePricePolicy> find(String code);

    void save(StandalonePricePolicy item);

    boolean remove(String code);

    List<StandalonePricePolicy> list();
}
