package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.List;
import java.util.Optional;

/** Keeps default spend limit preferences by code. */
public interface DefaultSpendLimitPreferenceStore {
    Optional<DefaultSpendLimitPreference> find(String code);

    void save(DefaultSpendLimitPreference item);

    boolean remove(String code);

    List<DefaultSpendLimitPreference> list();
}
