package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;

/** A rule a lenient approval chain slot must pass. Check returns its problems, or none. */
public interface LenientApprovalChainSlotRule {
    List<String> check(LenientApprovalChainSlot item);
}
