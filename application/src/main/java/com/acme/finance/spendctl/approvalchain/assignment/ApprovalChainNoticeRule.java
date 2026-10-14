package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;

/** A rule a approval chain notice must pass. Check returns its problems, or none. */
public interface ApprovalChainNoticeRule {
    List<String> check(ApprovalChainNotice item);
}
