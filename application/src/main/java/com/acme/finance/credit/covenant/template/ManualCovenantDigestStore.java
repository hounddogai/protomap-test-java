package com.acme.finance.credit.covenant.template;

import java.util.List;
import java.util.Optional;

/** Keeps manual covenant digests by code. */
public interface ManualCovenantDigestStore {
    Optional<ManualCovenantDigest> find(String code);

    void save(ManualCovenantDigest item);

    boolean remove(String code);

    List<ManualCovenantDigest> list();
}
