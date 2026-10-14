package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps manual accrual windows by code. */
public interface ManualAccrualWindowStore {
    Optional<ManualAccrualWindow> find(String code);

    void save(ManualAccrualWindow item);

    boolean remove(String code);

    List<ManualAccrualWindow> list();
}
