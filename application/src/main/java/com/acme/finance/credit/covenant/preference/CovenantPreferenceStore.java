package com.acme.finance.credit.covenant.preference;

import java.util.List;
import java.util.Optional;

/** Keeps covenant preferences by code. */
public interface CovenantPreferenceStore {
    Optional<CovenantPreference> find(String code);

    void save(CovenantPreference item);

    boolean remove(String code);

    List<CovenantPreference> list();
}
