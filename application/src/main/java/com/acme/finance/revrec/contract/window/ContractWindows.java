package com.acme.finance.revrec.contract.window;

public final class ContractWindows {
    private ContractWindows() {}

    /** Starts a contract window in status proposed. */
    public static ContractWindow newContractWindow(String code, String label) {
        return new ContractWindow(code, label, "", "", 0, 0.0, "", 0, ContractWindowStatus.PROPOSED);
    }
}
