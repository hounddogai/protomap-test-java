package com.acme.finance.taxops.nexus.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive nexus bundles by code. */
public interface AdaptiveNexusBundleStore {
    Optional<AdaptiveNexusBundle> find(String code);

    void save(AdaptiveNexusBundle item);

    boolean remove(String code);

    List<AdaptiveNexusBundle> list();
}
