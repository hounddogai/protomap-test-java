package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;
import java.util.Optional;

/** Keeps cash position entries by code. */
public interface CashPositionEntryStore {
    Optional<CashPositionEntry> find(String code);

    void save(CashPositionEntry item);

    boolean remove(String code);

    List<CashPositionEntry> list();
}
