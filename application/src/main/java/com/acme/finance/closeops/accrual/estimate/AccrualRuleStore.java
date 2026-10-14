package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps accrual rules by code. */
public interface AccrualRuleStore {
    Optional<AccrualRule> find(String code);

    void save(AccrualRule item);

    boolean remove(String code);

    List<AccrualRule> list();
}
