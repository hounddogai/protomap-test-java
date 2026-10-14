package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;

/** A rule a approval chain mapping must pass. Check returns its problems, or none. */
public interface ApprovalChainMappingRule {
    List<String> check(ApprovalChainMapping item);
}
