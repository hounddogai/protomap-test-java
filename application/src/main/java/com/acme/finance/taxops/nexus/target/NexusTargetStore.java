package com.acme.finance.taxops.nexus.target;

import java.util.List;
import java.util.Optional;

/** Keeps nexus targets by code. */
public interface NexusTargetStore {
    Optional<NexusTarget> find(String code);

    void save(NexusTarget item);

    boolean remove(String code);

    List<NexusTarget> list();
}
