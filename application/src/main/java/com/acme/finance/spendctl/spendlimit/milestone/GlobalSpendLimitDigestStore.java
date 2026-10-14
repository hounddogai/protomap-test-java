package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global spend limit digests by code. */
public interface GlobalSpendLimitDigestStore {
    Optional<GlobalSpendLimitDigest> find(String code);

    void save(GlobalSpendLimitDigest item);

    boolean remove(String code);

    List<GlobalSpendLimitDigest> list();
}
