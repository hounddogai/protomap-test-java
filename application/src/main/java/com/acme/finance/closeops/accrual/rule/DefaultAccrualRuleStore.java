package com.acme.finance.closeops.accrual.rule;

import java.util.List;
import java.util.Optional;

/** Keeps default accrual rules by code. */
public interface DefaultAccrualRuleStore {
    Optional<DefaultAccrualRule> find(String code);

    void save(DefaultAccrualRule item);

    boolean remove(String code);

    List<DefaultAccrualRule> list();
}
