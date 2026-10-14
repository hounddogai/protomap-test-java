package com.acme.finance.revrec.contract.segment;

public final class DefaultContractBundles {
    private DefaultContractBundles() {}

    /** Starts a default contract bundle in status proposed. */
    public static DefaultContractBundle newDefaultContractBundle(String code, String name) {
        return new DefaultContractBundle(
                code,
                name,
                "",
                "",
                "",
                0.0,
                "",
                0.0,
                0,
                0.0,
                "",
                DefaultContractBundleStatus.PROPOSED);
    }
}
