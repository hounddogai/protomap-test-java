package com.acme.finance.investor.capitalcall.window;

import java.util.List;
import java.util.Optional;

/** Keeps tiered capital call digests by code. */
public interface TieredCapitalCallDigestStore {
    Optional<TieredCapitalCallDigest> find(String code);

    void save(TieredCapitalCallDigest item);

    boolean remove(String code);

    List<TieredCapitalCallDigest> list();
}
