package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;

/** A rule a approval chain group must pass. Check returns its problems, or none. */
public interface ApprovalChainGroupRule {
    List<String> check(ApprovalChainGroup item);
}
