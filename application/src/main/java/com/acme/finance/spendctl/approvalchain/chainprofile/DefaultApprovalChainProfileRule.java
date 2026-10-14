package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;

/** A rule a default approval chain profile must pass. Check returns its problems, or none. */
public interface DefaultApprovalChainProfileRule {
    List<String> check(DefaultApprovalChainProfile item);
}
