package com.acme.finance.spendctl.spendlimit.target;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit digests by code. */
public interface SpendLimitDigestStore {
    Optional<SpendLimitDigest> find(String code);

    void save(SpendLimitDigest item);

    boolean remove(String code);

    List<SpendLimitDigest> list();
}
