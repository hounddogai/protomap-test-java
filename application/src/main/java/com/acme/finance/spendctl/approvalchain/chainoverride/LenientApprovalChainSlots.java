package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;

public final class LenientApprovalChainSlots {
    private LenientApprovalChainSlots() {}

    /** Starts a lenient approval chain slot in status draft. */
    public static LenientApprovalChainSlot newLenientApprovalChainSlot(String code, String label) {
        return new LenientApprovalChainSlot(
                code,
                label,
                new ArrayList<>(),
                0.0,
                false,
                0,
                "",
                "",
                LenientApprovalChainSlotStatus.DRAFT);
    }
}
