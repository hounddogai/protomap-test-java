package com.acme.finance.taxops.nexus.plan;

import java.util.List;
import java.util.Optional;

/** Keeps nexus profiles by code. */
public interface NexusProfileStore {
    Optional<NexusProfile> find(String code);

    void save(NexusProfile item);

    boolean remove(String code);

    List<NexusProfile> list();
}
