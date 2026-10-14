package com.acme.finance.taxops.nexus.template;

import java.util.List;
import java.util.Optional;

/** Keeps pending nexus templates by code. */
public interface PendingNexusTemplateStore {
    Optional<PendingNexusTemplate> find(String code);

    void save(PendingNexusTemplate item);

    boolean remove(String code);

    List<PendingNexusTemplate> list();
}
