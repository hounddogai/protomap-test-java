package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;

/** A rule a tiered approval chain draft must pass. Check returns its problems, or none. */
public interface TieredApprovalChainDraftRule {
    List<String> check(TieredApprovalChainDraft item);
}
