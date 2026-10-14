package com.acme.finance.taxops.provision.summary;

import java.util.List;
import java.util.Optional;

/** Keeps lenient provision cycles by code. */
public interface LenientProvisionCycleStore {
    Optional<LenientProvisionCycle> find(String code);

    void save(LenientProvisionCycle item);

    boolean remove(String code);

    List<LenientProvisionCycle> list();
}
