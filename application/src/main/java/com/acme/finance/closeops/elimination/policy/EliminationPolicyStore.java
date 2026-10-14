package com.acme.finance.closeops.elimination.policy;

import java.util.List;
import java.util.Optional;

/** Keeps elimination policies by code. */
public interface EliminationPolicyStore {
    Optional<EliminationPolicy> find(String code);

    void save(EliminationPolicy item);

    boolean remove(String code);

    List<EliminationPolicy> list();
}
