package com.acme.finance.spendctl.approvalchain.overrideitem;

public final class ApprovalChainPreferences {
    private ApprovalChainPreferences() {}

    /** Starts a approval chain preference in status requested. */
    public static ApprovalChainPreference newApprovalChainPreference(String code, String name) {
        return new ApprovalChainPreference(
                code,
                name,
                0.0,
                0,
                false,
                "",
                0,
                false,
                0.0,
                0.0,
                0.0,
                ApprovalChainPreferenceStatus.REQUESTED);
    }
}
