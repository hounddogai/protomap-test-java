package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.List;
import java.util.Optional;

/** Keeps cash position slots by code. */
public interface CashPositionSlotStore {
    Optional<CashPositionSlot> find(String code);

    void save(CashPositionSlot item);

    boolean remove(String code);

    List<CashPositionSlot> list();
}
