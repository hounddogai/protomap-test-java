package com.acme.finance.revrec.contract.recorditem;

public final class ContractBundles {
    private ContractBundles() {}

    /** Starts a contract bundle in status open. */
    public static ContractBundle newContractBundle(String code, String name) {
        return new ContractBundle(code, name, 0, false, "", "", "", ContractBundleStatus.OPEN);
    }
}
