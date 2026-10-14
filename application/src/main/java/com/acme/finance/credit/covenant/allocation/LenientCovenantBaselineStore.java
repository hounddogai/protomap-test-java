package com.acme.finance.credit.covenant.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps lenient covenant baselines by code. */
public interface LenientCovenantBaselineStore {
    Optional<LenientCovenantBaseline> find(String code);

    void save(LenientCovenantBaseline item);

    boolean remove(String code);

    List<LenientCovenantBaseline> list();
}
