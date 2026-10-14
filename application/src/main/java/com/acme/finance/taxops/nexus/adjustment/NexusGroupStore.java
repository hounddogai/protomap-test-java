package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps nexus groups by code. */
public interface NexusGroupStore {
    Optional<NexusGroup> find(String code);

    void save(NexusGroup item);

    boolean remove(String code);

    List<NexusGroup> list();
}
