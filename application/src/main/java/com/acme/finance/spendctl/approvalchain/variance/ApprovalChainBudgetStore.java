package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain budgets by code. */
public interface ApprovalChainBudgetStore {
    Optional<ApprovalChainBudget> find(String code);

    void save(ApprovalChainBudget item);

    boolean remove(String code);

    List<ApprovalChainBudget> list();
}
