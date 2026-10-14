package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal approval chain plans by code. */
public interface SeasonalApprovalChainPlanStore {
    Optional<SeasonalApprovalChainPlan> find(String code);

    void save(SeasonalApprovalChainPlan item);

    boolean remove(String code);

    List<SeasonalApprovalChainPlan> list();
}
