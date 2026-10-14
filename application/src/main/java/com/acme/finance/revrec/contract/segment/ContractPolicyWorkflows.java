package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractPolicyWorkflows {
    private ContractPolicyWorkflows() {}

    public static ContractPolicyDesk newContractPolicyDesk(ContractPolicyStore store, Clock clock) {
        return new ContractPolicyDesk(
                store,
                ContractPolicyRules.defaultContractPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
