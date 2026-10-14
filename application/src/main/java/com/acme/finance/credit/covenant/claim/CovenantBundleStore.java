package com.acme.finance.credit.covenant.claim;

import java.util.List;
import java.util.Optional;

/** Keeps covenant bundles by code. */
public interface CovenantBundleStore {
    Optional<CovenantBundle> find(String code);

    void save(CovenantBundle item);

    boolean remove(String code);

    List<CovenantBundle> list();
}
