package com.acme.finance.taxops.nexus.template;

import java.util.List;
import java.util.Optional;

/** Keeps capped nexus profiles by code. */
public interface CappedNexusProfileStore {
    Optional<CappedNexusProfile> find(String code);

    void save(CappedNexusProfile item);

    boolean remove(String code);

    List<CappedNexusProfile> list();
}
