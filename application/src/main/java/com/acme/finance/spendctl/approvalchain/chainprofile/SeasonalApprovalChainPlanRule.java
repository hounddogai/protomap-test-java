package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;

/** A rule a seasonal approval chain plan must pass. Check returns its problems, or none. */
public interface SeasonalApprovalChainPlanRule {
    List<String> check(SeasonalApprovalChainPlan item);
}
