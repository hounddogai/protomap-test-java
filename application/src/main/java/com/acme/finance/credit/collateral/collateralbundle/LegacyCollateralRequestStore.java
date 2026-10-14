package com.acme.finance.credit.collateral.collateralbundle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy collateral requests by code. */
public interface LegacyCollateralRequestStore {
    Optional<LegacyCollateralRequest> find(String code);

    void save(LegacyCollateralRequest item);

    boolean remove(String code);

    List<LegacyCollateralRequest> list();
}
