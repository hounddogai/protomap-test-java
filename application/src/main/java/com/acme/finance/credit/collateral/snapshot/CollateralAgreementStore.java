package com.acme.finance.credit.collateral.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps collateral agreements by code. */
public interface CollateralAgreementStore {
    Optional<CollateralAgreement> find(String code);

    void save(CollateralAgreement item);

    boolean remove(String code);

    List<CollateralAgreement> list();
}
