package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;

/** A rule a scheduled approval chain override must pass. Check returns its problems, or none. */
public interface ScheduledApprovalChainOverrideRule {
    List<String> check(ScheduledApprovalChainOverride item);
}
