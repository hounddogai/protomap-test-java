package com.acme.finance.credit.limitbreach.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach slots by code. */
public interface LimitBreachSlotStore {
    Optional<LimitBreachSlot> find(String code);

    void save(LimitBreachSlot item);

    boolean remove(String code);

    List<LimitBreachSlot> list();
}
