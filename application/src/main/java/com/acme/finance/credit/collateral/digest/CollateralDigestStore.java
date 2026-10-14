package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral digests by code. */
public interface CollateralDigestStore {
    Optional<CollateralDigest> find(String code);

    void save(CollateralDigest item);

    boolean remove(String code);

    List<CollateralDigest> list();
}
