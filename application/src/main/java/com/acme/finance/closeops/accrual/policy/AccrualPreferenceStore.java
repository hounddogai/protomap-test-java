package com.acme.finance.closeops.accrual.policy;

import java.util.List;
import java.util.Optional;

/** Keeps accrual preferences by code. */
public interface AccrualPreferenceStore {
    Optional<AccrualPreference> find(String code);

    void save(AccrualPreference item);

    boolean remove(String code);

    List<AccrualPreference> list();
}
