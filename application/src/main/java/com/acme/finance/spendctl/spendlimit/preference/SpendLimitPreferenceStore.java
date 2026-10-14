package com.acme.finance.spendctl.spendlimit.preference;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit preferences by code. */
public interface SpendLimitPreferenceStore {
    Optional<SpendLimitPreference> find(String code);

    void save(SpendLimitPreference item);

    boolean remove(String code);

    List<SpendLimitPreference> list();
}
