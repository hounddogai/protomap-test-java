package com.acme.finance.credit.creditline.plan;

import java.util.List;
import java.util.Optional;

/** Keeps credit line overrides by code. */
public interface CreditLineOverrideStore {
    Optional<CreditLineOverride> find(String code);

    void save(CreditLineOverride item);

    boolean remove(String code);

    List<CreditLineOverride> list();
}
