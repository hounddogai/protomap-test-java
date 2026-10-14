package com.acme.finance.credit.collateral.policy;

import java.util.List;
import java.util.Optional;

/** Keeps collateral policies by code. */
public interface CollateralPolicyStore {
    Optional<CollateralPolicy> find(String code);

    void save(CollateralPolicy item);

    boolean remove(String code);

    List<CollateralPolicy> list();
}
