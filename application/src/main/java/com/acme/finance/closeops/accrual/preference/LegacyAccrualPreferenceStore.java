package com.acme.finance.closeops.accrual.preference;

import java.util.List;
import java.util.Optional;

/** Keeps legacy accrual preferences by code. */
public interface LegacyAccrualPreferenceStore {
    Optional<LegacyAccrualPreference> find(String code);

    void save(LegacyAccrualPreference item);

    boolean remove(String code);

    List<LegacyAccrualPreference> list();
}
