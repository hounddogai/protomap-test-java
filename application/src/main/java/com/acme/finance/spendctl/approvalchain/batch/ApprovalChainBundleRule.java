package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;

/** A rule a approval chain bundle must pass. Check returns its problems, or none. */
public interface ApprovalChainBundleRule {
    List<String> check(ApprovalChainBundle item);
}
