package com.acme.finance.revrec.contract.agreement;

import java.util.HashMap;

public final class ContractGroups {
    private ContractGroups() {}

    /** Starts a contract group in status new. */
    public static ContractGroup newContractGroup(String code, String label) {
        return new ContractGroup(code, label, 0.0, new HashMap<>(), 0.0, ContractGroupStatus.NEW);
    }
}
