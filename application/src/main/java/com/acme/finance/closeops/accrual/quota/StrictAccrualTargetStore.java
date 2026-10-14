package com.acme.finance.closeops.accrual.quota;

import java.util.List;
import java.util.Optional;

/** Keeps strict accrual targets by code. */
public interface StrictAccrualTargetStore {
    Optional<StrictAccrualTarget> find(String code);

    void save(StrictAccrualTarget item);

    boolean remove(String code);

    List<StrictAccrualTarget> list();
}
