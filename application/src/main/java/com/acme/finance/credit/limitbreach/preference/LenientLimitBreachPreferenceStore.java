package com.acme.finance.credit.limitbreach.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lenient limit breach preferences by code. */
public interface LenientLimitBreachPreferenceStore {
    Optional<LenientLimitBreachPreference> find(String code);

    void save(LenientLimitBreachPreference item);

    boolean remove(String code);

    List<LenientLimitBreachPreference> list();
}
