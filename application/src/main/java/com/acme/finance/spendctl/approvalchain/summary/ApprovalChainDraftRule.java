package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;

/** A rule a approval chain draft must pass. Check returns its problems, or none. */
public interface ApprovalChainDraftRule {
    List<String> check(ApprovalChainDraft item);
}
