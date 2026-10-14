package com.acme.finance.credit.collateral.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps global collateral ledgers by code. */
public interface GlobalCollateralLedgerStore {
    Optional<GlobalCollateralLedger> find(String code);

    void save(GlobalCollateralLedger item);

    boolean remove(String code);

    List<GlobalCollateralLedger> list();
}
