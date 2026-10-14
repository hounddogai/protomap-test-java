package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;
import java.util.Optional;

/** Keeps lenient cash position targets by code. */
public interface LenientCashPositionTargetStore {
    Optional<LenientCashPositionTarget> find(String code);

    void save(LenientCashPositionTarget item);

    boolean remove(String code);

    List<LenientCashPositionTarget> list();
}
