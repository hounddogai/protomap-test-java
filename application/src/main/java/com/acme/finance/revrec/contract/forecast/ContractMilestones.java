package com.acme.finance.revrec.contract.forecast;

import java.util.HashMap;

public final class ContractMilestones {
    private ContractMilestones() {}

    /** Starts a contract milestone in status planned. */
    public static ContractMilestone newContractMilestone(String code, String name) {
        return new ContractMilestone(code, name, 0, "", "", new HashMap<>(), 0, "", ContractMilestoneStatus.PLANNED);
    }
}
