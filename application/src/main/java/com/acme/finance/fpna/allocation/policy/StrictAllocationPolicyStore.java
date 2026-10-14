package com.acme.finance.fpna.allocation.policy;

import java.util.List;
import java.util.Optional;

/** Keeps strict allocation policies by code. */
public interface StrictAllocationPolicyStore {
    Optional<StrictAllocationPolicy> find(String code);

    void save(StrictAllocationPolicy item);

    boolean remove(String code);

    List<StrictAllocationPolicy> list();
}
