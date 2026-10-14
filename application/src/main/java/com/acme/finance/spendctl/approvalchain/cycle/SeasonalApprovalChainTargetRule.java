package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.List;

/** A rule a seasonal approval chain target must pass. Check returns its problems, or none. */
public interface SeasonalApprovalChainTargetRule {
    List<String> check(SeasonalApprovalChainTarget item);
}
