package com.acme.finance.investor.nav.navdigest;

import java.util.List;
import java.util.Optional;

/** Keeps strict nav digests by code. */
public interface StrictNavDigestStore {
    Optional<StrictNavDigest> find(String code);

    void save(StrictNavDigest item);

    boolean remove(String code);

    List<StrictNavDigest> list();
}
