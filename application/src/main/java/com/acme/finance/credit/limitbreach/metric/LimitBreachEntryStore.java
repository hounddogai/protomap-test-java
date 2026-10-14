package com.acme.finance.credit.limitbreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach entries by code. */
public interface LimitBreachEntryStore {
    Optional<LimitBreachEntry> find(String code);

    void save(LimitBreachEntry item);

    boolean remove(String code);

    List<LimitBreachEntry> list();
}
