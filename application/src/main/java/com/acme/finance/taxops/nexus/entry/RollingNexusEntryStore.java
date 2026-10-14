package com.acme.finance.taxops.nexus.entry;

import java.util.List;
import java.util.Optional;

/** Keeps rolling nexus entries by code. */
public interface RollingNexusEntryStore {
    Optional<RollingNexusEntry> find(String code);

    void save(RollingNexusEntry item);

    boolean remove(String code);

    List<RollingNexusEntry> list();
}
