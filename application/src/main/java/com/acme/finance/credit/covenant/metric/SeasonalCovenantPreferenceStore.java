package com.acme.finance.credit.covenant.metric;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal covenant preferences by code. */
public interface SeasonalCovenantPreferenceStore {
    Optional<SeasonalCovenantPreference> find(String code);

    void save(SeasonalCovenantPreference item);

    boolean remove(String code);

    List<SeasonalCovenantPreference> list();
}
