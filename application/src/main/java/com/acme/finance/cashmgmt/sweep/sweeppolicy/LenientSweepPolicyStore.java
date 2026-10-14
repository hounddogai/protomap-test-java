package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;
import java.util.Optional;

/** Keeps lenient sweep policies by code. */
public interface LenientSweepPolicyStore {
    Optional<LenientSweepPolicy> find(String code);

    void save(LenientSweepPolicy item);

    boolean remove(String code);

    List<LenientSweepPolicy> list();
}
