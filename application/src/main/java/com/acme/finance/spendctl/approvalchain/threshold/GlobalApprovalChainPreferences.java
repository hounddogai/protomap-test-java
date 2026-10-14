package com.acme.finance.spendctl.approvalchain.threshold;

public final class GlobalApprovalChainPreferences {
    private GlobalApprovalChainPreferences() {}

    /** Starts a global approval chain preference in status new. */
    public static GlobalApprovalChainPreference newGlobalApprovalChainPreference(String code, String name) {
        return new GlobalApprovalChainPreference(
                code,
                name,
                0.0,
                "",
                "",
                0,
                0.0,
                0,
                GlobalApprovalChainPreferenceStatus.NEW);
    }
}
