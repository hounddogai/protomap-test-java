package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;
import java.util.Optional;

/** Keeps cash position policies by code. */
public interface CashPositionPolicyStore {
    Optional<CashPositionPolicy> find(String code);

    void save(CashPositionPolicy item);

    boolean remove(String code);

    List<CashPositionPolicy> list();
}
