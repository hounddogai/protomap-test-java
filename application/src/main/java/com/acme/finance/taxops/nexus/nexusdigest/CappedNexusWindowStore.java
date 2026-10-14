package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;
import java.util.Optional;

/** Keeps capped nexus windows by code. */
public interface CappedNexusWindowStore {
    Optional<CappedNexusWindow> find(String code);

    void save(CappedNexusWindow item);

    boolean remove(String code);

    List<CappedNexusWindow> list();
}
