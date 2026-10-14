package com.acme.finance.revrec.standaloneprice.window;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price assignments by code. */
public interface StandalonePriceAssignmentStore {
    Optional<StandalonePriceAssignment> find(String code);

    void save(StandalonePriceAssignment item);

    boolean remove(String code);

    List<StandalonePriceAssignment> list();
}
