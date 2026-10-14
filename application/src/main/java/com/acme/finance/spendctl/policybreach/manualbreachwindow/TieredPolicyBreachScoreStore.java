package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps tiered policy breach scores by code. */
public interface TieredPolicyBreachScoreStore {
    Optional<TieredPolicyBreachScore> find(String code);

    void save(TieredPolicyBreachScore item);

    boolean remove(String code);

    List<TieredPolicyBreachScore> list();
}
