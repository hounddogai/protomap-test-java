package com.acme.finance.taxops.nexus.budget;

import java.util.List;
import java.util.Optional;

/** Keeps global nexus digests by code. */
public interface GlobalNexusDigestStore {
    Optional<GlobalNexusDigest> find(String code);

    void save(GlobalNexusDigest item);

    boolean remove(String code);

    List<GlobalNexusDigest> list();
}
