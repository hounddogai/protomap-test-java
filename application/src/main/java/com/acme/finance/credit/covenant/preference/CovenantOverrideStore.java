package com.acme.finance.credit.covenant.preference;

import java.util.List;
import java.util.Optional;

/** Keeps covenant overrides by code. */
public interface CovenantOverrideStore {
    Optional<CovenantOverride> find(String code);

    void save(CovenantOverride item);

    boolean remove(String code);

    List<CovenantOverride> list();
}
