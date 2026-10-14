package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive collateral claims by code. */
public interface AdaptiveCollateralClaimStore {
    Optional<AdaptiveCollateralClaim> find(String code);

    void save(AdaptiveCollateralClaim item);

    boolean remove(String code);

    List<AdaptiveCollateralClaim> list();
}
