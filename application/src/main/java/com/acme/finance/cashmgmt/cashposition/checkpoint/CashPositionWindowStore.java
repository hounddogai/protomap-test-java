package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps cash position windows by code. */
public interface CashPositionWindowStore {
    Optional<CashPositionWindow> find(String code);

    void save(CashPositionWindow item);

    boolean remove(String code);

    List<CashPositionWindow> list();
}
