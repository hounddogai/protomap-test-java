package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return slots by code. */
public interface StatutoryReturnSlotStore {
    Optional<StatutoryReturnSlot> find(String code);

    void save(StatutoryReturnSlot item);

    boolean remove(String code);

    List<StatutoryReturnSlot> list();
}
