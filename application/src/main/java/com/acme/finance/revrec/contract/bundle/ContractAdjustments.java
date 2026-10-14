package com.acme.finance.revrec.contract.bundle;

import java.util.HashMap;

public final class ContractAdjustments {
    private ContractAdjustments() {}

    /** Starts a contract adjustment in status requested. */
    public static ContractAdjustment newContractAdjustment(String code, String label) {
        return new ContractAdjustment(code, label, 0, 0.0, new HashMap<>(), "", ContractAdjustmentStatus.REQUESTED);
    }
}
