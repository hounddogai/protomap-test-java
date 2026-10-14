package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractRecordWorkflows {
    private ContractRecordWorkflows() {}

    public static ContractRecordDesk newContractRecordDesk(ContractRecordStore store, Clock clock) {
        return new ContractRecordDesk(
                store,
                ContractRecordRules.defaultContractRecordValidator(),
                clock,
                new ArrayList<>(),
                ContractRecordEngines.defaultContractRecordEngine());
    }
}
