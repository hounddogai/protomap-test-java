package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;

/** A rule a approval chain record must pass. Check returns its problems, or none. */
public interface ApprovalChainRecordRule {
    List<String> check(ApprovalChainRecord item);
}
