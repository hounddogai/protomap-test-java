package com.acme.finance.taxops.nexus.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps nexus entries by code. */
public interface NexusEntryStore {
    Optional<NexusEntry> find(String code);

    void save(NexusEntry item);

    boolean remove(String code);

    List<NexusEntry> list();
}
