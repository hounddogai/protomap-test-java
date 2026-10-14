package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps regional reconciliation exceptions by code. */
public interface RegionalReconciliationExceptionStore {
    Optional<RegionalReconciliationException> find(String code);

    void save(RegionalReconciliationException item);

    boolean remove(String code);

    List<RegionalReconciliationException> list();
}
