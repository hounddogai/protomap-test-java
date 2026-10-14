package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price estimates by code. */
public interface StandalonePriceEstimateStore {
    Optional<StandalonePriceEstimate> find(String code);

    void save(StandalonePriceEstimate item);

    boolean remove(String code);

    List<StandalonePriceEstimate> list();
}
