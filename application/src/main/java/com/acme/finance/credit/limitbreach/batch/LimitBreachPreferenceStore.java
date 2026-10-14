package com.acme.finance.credit.limitbreach.batch;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach preferences by code. */
public interface LimitBreachPreferenceStore {
    Optional<LimitBreachPreference> find(String code);

    void save(LimitBreachPreference item);

    boolean remove(String code);

    List<LimitBreachPreference> list();
}
