package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;

/** A rule a global approval chain preference must pass. Check returns its problems, or none. */
public interface GlobalApprovalChainPreferenceRule {
    List<String> check(GlobalApprovalChainPreference item);
}
