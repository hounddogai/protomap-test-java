package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;
import java.util.Optional;

/** Keeps weighted nexus digests by code. */
public interface WeightedNexusDigestStore {
    Optional<WeightedNexusDigest> find(String code);

    void save(WeightedNexusDigest item);

    boolean remove(String code);

    List<WeightedNexusDigest> list();
}
