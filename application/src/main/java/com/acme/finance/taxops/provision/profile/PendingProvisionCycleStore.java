package com.acme.finance.taxops.provision.profile;

import java.util.List;
import java.util.Optional;

/** Keeps pending provision cycles by code. */
public interface PendingProvisionCycleStore {
    Optional<PendingProvisionCycle> find(String code);

    void save(PendingProvisionCycle item);

    boolean remove(String code);

    List<PendingProvisionCycle> list();
}
