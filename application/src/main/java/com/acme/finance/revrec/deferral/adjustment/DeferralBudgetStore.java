package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps deferral budgets by code. */
public interface DeferralBudgetStore {
    Optional<DeferralBudget> find(String code);

    void save(DeferralBudget item);

    boolean remove(String code);

    List<DeferralBudget> list();
}
