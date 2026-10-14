package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;

/** A rule a approval chain template must pass. Check returns its problems, or none. */
public interface ApprovalChainTemplateRule {
    List<String> check(ApprovalChainTemplate item);
}
