package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach records by code. */
public interface LimitBreachRecordStore {
    Optional<LimitBreachRecord> find(String code);

    void save(LimitBreachRecord item);

    boolean remove(String code);

    List<LimitBreachRecord> list();
}
