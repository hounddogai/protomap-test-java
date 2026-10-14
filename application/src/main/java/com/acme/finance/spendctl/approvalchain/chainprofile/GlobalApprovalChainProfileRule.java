package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;

/** A rule a global approval chain profile must pass. Check returns its problems, or none. */
public interface GlobalApprovalChainProfileRule {
    List<String> check(GlobalApprovalChainProfile item);
}
