package com.acme.finance.revrec.contract.quota;

public final class DefaultContractGroups {
    private DefaultContractGroups() {}

    /** Starts a default contract group in status draft. */
    public static DefaultContractGroup newDefaultContractGroup(String code, String label) {
        return new DefaultContractGroup(code, label, "", "", 0, 0.0, "", false, DefaultContractGroupStatus.DRAFT);
    }
}
