package com.acme.finance.credit.collateral.collateralestimate;

import java.util.List;
import java.util.Optional;

/** Keeps collateral ledgers by code. */
public interface CollateralLedgerStore {
    Optional<CollateralLedger> find(String code);

    void save(CollateralLedger item);

    boolean remove(String code);

    List<CollateralLedger> list();
}
