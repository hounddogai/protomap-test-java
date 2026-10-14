package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;

/** A rule a approval chain preference must pass. Check returns its problems, or none. */
public interface ApprovalChainPreferenceRule {
    List<String> check(ApprovalChainPreference item);
}
