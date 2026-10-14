package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive sweep policies by code. */
public interface AdaptiveSweepPolicyStore {
    Optional<AdaptiveSweepPolicy> find(String code);

    void save(AdaptiveSweepPolicy item);

    boolean remove(String code);

    List<AdaptiveSweepPolicy> list();
}
