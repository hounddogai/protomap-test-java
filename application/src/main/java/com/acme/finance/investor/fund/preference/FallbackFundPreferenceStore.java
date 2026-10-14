package com.acme.finance.investor.fund.preference;

import java.util.List;
import java.util.Optional;

/** Keeps fallback fund preferences by code. */
public interface FallbackFundPreferenceStore {
    Optional<FallbackFundPreference> find(String code);

    void save(FallbackFundPreference item);

    boolean remove(String code);

    List<FallbackFundPreference> list();
}
