package com.acme.finance.closeops.accrual.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps capped accrual rules by code. */
public interface CappedAccrualRuleStore {
    Optional<CappedAccrualRule> find(String code);

    void save(CappedAccrualRule item);

    boolean remove(String code);

    List<CappedAccrualRule> list();
}
