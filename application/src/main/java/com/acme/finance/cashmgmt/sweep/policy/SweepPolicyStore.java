package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;
import java.util.Optional;

/** Keeps sweep policies by code. */
public interface SweepPolicyStore {
    Optional<SweepPolicy> find(String code);

    void save(SweepPolicy item);

    boolean remove(String code);

    List<SweepPolicy> list();
}
