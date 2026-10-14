package com.acme.finance.credit.collateral.policy;

import java.util.List;
import java.util.Optional;

/** Keeps lenient collateral exceptions by code. */
public interface LenientCollateralExceptionStore {
    Optional<LenientCollateralException> find(String code);

    void save(LenientCollateralException item);

    boolean remove(String code);

    List<LenientCollateralException> list();
}
