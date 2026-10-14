package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps accrual targets by code. */
public interface AccrualTargetStore {
    Optional<AccrualTarget> find(String code);

    void save(AccrualTarget item);

    boolean remove(String code);

    List<AccrualTarget> list();
}
