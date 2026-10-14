package com.acme.finance.taxops.nexus.score;

import java.util.List;
import java.util.Optional;

/** Keeps nexus windows by code. */
public interface NexusWindowStore {
    Optional<NexusWindow> find(String code);

    void save(NexusWindow item);

    boolean remove(String code);

    List<NexusWindow> list();
}
