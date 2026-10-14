package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps legacy policy breach windows by code. */
public interface LegacyPolicyBreachWindowStore {
    Optional<LegacyPolicyBreachWindow> find(String code);

    void save(LegacyPolicyBreachWindow item);

    boolean remove(String code);

    List<LegacyPolicyBreachWindow> list();
}
