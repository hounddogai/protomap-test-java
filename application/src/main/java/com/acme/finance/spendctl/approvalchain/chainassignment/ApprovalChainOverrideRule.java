package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;

/** A rule a approval chain override must pass. Check returns its problems, or none. */
public interface ApprovalChainOverrideRule {
    List<String> check(ApprovalChainOverride item);
}
