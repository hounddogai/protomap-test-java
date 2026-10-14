package com.acme.finance.spendctl.approvalchain.window;

import java.util.List;

/** A rule a approval chain window must pass. Check returns its problems, or none. */
public interface ApprovalChainWindowRule {
    List<String> check(ApprovalChainWindow item);
}
