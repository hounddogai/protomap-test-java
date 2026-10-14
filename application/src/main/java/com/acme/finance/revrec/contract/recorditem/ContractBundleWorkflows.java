package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractBundleWorkflows {
    private ContractBundleWorkflows() {}

    public static ContractBundleDesk newContractBundleDesk(ContractBundleStore store, Clock clock) {
        return new ContractBundleDesk(
                store,
                ContractBundleRules.defaultContractBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
