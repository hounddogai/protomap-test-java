package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price allocations by code. */
public interface StandalonePriceAllocationStore {
    Optional<StandalonePriceAllocation> find(String code);

    void save(StandalonePriceAllocation item);

    boolean remove(String code);

    List<StandalonePriceAllocation> list();
}
