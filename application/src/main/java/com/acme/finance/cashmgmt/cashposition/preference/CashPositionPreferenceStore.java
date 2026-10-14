package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.List;
import java.util.Optional;

/** Keeps cash position preferences by code. */
public interface CashPositionPreferenceStore {
    Optional<CashPositionPreference> find(String code);

    void save(CashPositionPreference item);

    boolean remove(String code);

    List<CashPositionPreference> list();
}
