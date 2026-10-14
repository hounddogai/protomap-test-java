package com.acme.finance.taxops.nexus.target;

import java.util.List;
import java.util.Optional;

/** Keeps legacy nexus entries by code. */
public interface LegacyNexusEntryStore {
    Optional<LegacyNexusEntry> find(String code);

    void save(LegacyNexusEntry item);

    boolean remove(String code);

    List<LegacyNexusEntry> list();
}
