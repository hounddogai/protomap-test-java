package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return digests by code. */
public interface StatutoryReturnDigestStore {
    Optional<StatutoryReturnDigest> find(String code);

    void save(StatutoryReturnDigest item);

    boolean remove(String code);

    List<StatutoryReturnDigest> list();
}
