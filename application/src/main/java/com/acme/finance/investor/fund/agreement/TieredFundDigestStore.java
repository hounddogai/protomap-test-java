package com.acme.finance.investor.fund.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps tiered fund digests by code. */
public interface TieredFundDigestStore {
    Optional<TieredFundDigest> find(String code);

    void save(TieredFundDigest item);

    boolean remove(String code);

    List<TieredFundDigest> list();
}
