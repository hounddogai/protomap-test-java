package com.acme.finance.credit.collateral.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps regional collateral agreements by code. */
public interface RegionalCollateralAgreementStore {
    Optional<RegionalCollateralAgreement> find(String code);

    void save(RegionalCollateralAgreement item);

    boolean remove(String code);

    List<RegionalCollateralAgreement> list();
}
