package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.List;
import java.util.Optional;

/** Keeps nexus bundles by code. */
public interface NexusBundleStore {
    Optional<NexusBundle> find(String code);

    void save(NexusBundle item);

    boolean remove(String code);

    List<NexusBundle> list();
}
