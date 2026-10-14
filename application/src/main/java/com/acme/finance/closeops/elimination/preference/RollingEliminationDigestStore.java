package com.acme.finance.closeops.elimination.preference;

import java.util.List;
import java.util.Optional;

/** Keeps rolling elimination digests by code. */
public interface RollingEliminationDigestStore {
    Optional<RollingEliminationDigest> find(String code);

    void save(RollingEliminationDigest item);

    boolean remove(String code);

    List<RollingEliminationDigest> list();
}
