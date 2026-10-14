package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;

/** A rule a legacy approval chain allocation must pass. Check returns its problems, or none. */
public interface LegacyApprovalChainAllocationRule {
    List<String> check(LegacyApprovalChainAllocation item);
}
