package com.acme.finance.investor.fund.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fund digests by code. */
public interface FundDigestStore {
    Optional<FundDigest> find(String code);

    void save(FundDigest item);

    boolean remove(String code);

    List<FundDigest> list();
}
