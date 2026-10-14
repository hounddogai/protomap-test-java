package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price segments by code. */
public interface StandalonePriceSegmentStore {
    Optional<StandalonePriceSegment> find(String code);

    void save(StandalonePriceSegment item);

    boolean remove(String code);

    List<StandalonePriceSegment> list();
}
