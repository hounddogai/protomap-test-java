package com.acme.finance.credit.collateral.segment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient collateral digests by code. */
public interface LenientCollateralDigestStore {
    Optional<LenientCollateralDigest> find(String code);

    void save(LenientCollateralDigest item);

    boolean remove(String code);

    List<LenientCollateralDigest> list();
}
