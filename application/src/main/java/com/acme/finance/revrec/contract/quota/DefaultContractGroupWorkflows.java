package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DefaultContractGroupWorkflows {
    private DefaultContractGroupWorkflows() {}

    public static DefaultContractGroupCoordinator newDefaultContractGroupCoordinator(DefaultContractGroupStore store, Clock clock, Registry flags) {
        return new DefaultContractGroupCoordinator(
                store,
                DefaultContractGroupRules.defaultDefaultContractGroupValidator(),
                clock,
                new ArrayList<>(),
                DefaultContractGroupEngines.defaultDefaultContractGroupEngine(flags));
    }
}
