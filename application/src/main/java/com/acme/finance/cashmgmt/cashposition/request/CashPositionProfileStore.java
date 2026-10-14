package com.acme.finance.cashmgmt.cashposition.request;

import java.util.List;
import java.util.Optional;

/** Keeps cash position profiles by code. */
public interface CashPositionProfileStore {
    Optional<CashPositionProfile> find(String code);

    void save(CashPositionProfile item);

    boolean remove(String code);

    List<CashPositionProfile> list();
}
