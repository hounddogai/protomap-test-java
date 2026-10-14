package com.acme.finance.spendctl.approvalchain.recorditem;

public final class ApprovalChainSlots {
    private ApprovalChainSlots() {}

    /** Starts a approval chain slot in status new. */
    public static ApprovalChainSlot newApprovalChainSlot(String code, String name) {
        return new ApprovalChainSlot(code, name, 0, false, 0, "", ApprovalChainSlotStatus.NEW);
    }
}
