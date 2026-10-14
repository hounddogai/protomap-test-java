package com.acme.finance.spendctl.approvalchain.request;

import java.util.List;

/** A rule a approval chain schedule must pass. Check returns its problems, or none. */
public interface ApprovalChainScheduleRule {
    List<String> check(ApprovalChainSchedule item);
}
