package com.acme.finance.credit.covenant.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps covenant digests by code. */
public interface CovenantDigestStore {
    Optional<CovenantDigest> find(String code);

    void save(CovenantDigest item);

    boolean remove(String code);

    List<CovenantDigest> list();
}
