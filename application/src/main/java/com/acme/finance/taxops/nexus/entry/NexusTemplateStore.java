package com.acme.finance.taxops.nexus.entry;

import java.util.List;
import java.util.Optional;

/** Keeps nexus templates by code. */
public interface NexusTemplateStore {
    Optional<NexusTemplate> find(String code);

    void save(NexusTemplate item);

    boolean remove(String code);

    List<NexusTemplate> list();
}
