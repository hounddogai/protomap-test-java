package com.acme.finance.investor.nav.digest;

import java.util.List;
import java.util.Optional;

/** Keeps rolling nav digests by code. */
public interface RollingNavDigestStore {
    Optional<RollingNavDigest> find(String code);

    void save(RollingNavDigest item);

    boolean remove(String code);

    List<RollingNavDigest> list();
}
