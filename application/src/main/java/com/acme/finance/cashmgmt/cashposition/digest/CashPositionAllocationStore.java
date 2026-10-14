package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;
import java.util.Optional;

/** Keeps cash position allocations by code. */
public interface CashPositionAllocationStore {
    Optional<CashPositionAllocation> find(String code);

    void save(CashPositionAllocation item);

    boolean remove(String code);

    List<CashPositionAllocation> list();
}
