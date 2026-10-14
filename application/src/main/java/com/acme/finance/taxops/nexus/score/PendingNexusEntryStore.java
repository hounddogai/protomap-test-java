package com.acme.finance.taxops.nexus.score;

import java.util.List;
import java.util.Optional;

/** Keeps pending nexus entries by code. */
public interface PendingNexusEntryStore {
    Optional<PendingNexusEntry> find(String code);

    void save(PendingNexusEntry item);

    boolean remove(String code);

    List<PendingNexusEntry> list();
}
