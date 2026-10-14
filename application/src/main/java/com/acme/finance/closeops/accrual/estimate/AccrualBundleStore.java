package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps accrual bundles by code. */
public interface AccrualBundleStore {
    Optional<AccrualBundle> find(String code);

    void save(AccrualBundle item);

    boolean remove(String code);

    List<AccrualBundle> list();
}
