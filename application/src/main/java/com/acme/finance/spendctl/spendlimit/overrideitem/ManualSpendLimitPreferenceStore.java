package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps manual spend limit preferences by code. */
public interface ManualSpendLimitPreferenceStore {
    Optional<ManualSpendLimitPreference> find(String code);

    void save(ManualSpendLimitPreference item);

    boolean remove(String code);

    List<ManualSpendLimitPreference> list();
}
