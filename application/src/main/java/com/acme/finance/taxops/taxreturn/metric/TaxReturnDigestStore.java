package com.acme.finance.taxops.taxreturn.metric;

import java.util.List;
import java.util.Optional;

/** Keeps tax return digests by code. */
public interface TaxReturnDigestStore {
    Optional<TaxReturnDigest> find(String code);

    void save(TaxReturnDigest item);

    boolean remove(String code);

    List<TaxReturnDigest> list();
}
