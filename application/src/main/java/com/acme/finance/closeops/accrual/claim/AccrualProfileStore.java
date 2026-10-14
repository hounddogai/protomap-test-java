package com.acme.finance.closeops.accrual.claim;

import java.util.List;
import java.util.Optional;

/** Keeps accrual profiles by code. */
public interface AccrualProfileStore {
    Optional<AccrualProfile> find(String code);

    void save(AccrualProfile item);

    boolean remove(String code);

    List<AccrualProfile> list();
}
