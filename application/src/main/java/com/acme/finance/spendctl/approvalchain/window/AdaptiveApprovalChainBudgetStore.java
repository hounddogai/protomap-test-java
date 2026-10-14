package com.acme.finance.spendctl.approvalchain.window;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive approval chain budgets by code. */
public interface AdaptiveApprovalChainBudgetStore {
    Optional<AdaptiveApprovalChainBudget> find(String code);

    void save(AdaptiveApprovalChainBudget item);

    boolean remove(String code);

    List<AdaptiveApprovalChainBudget> list();
}
