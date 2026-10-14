package com.acme.finance.credit.collateral.digest;

import java.util.List;
import java.util.Optional;

/** Keeps collateral notices by code. */
public interface CollateralNoticeStore {
    Optional<CollateralNotice> find(String code);

    void save(CollateralNotice item);

    boolean remove(String code);

    List<CollateralNotice> list();
}
