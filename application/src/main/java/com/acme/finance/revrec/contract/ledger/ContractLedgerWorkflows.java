package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractLedgerWorkflows {
    private ContractLedgerWorkflows() {}

    public static ContractLedgerCoordinator newContractLedgerCoordinator(ContractLedgerStore store, Clock clock) {
        return new ContractLedgerCoordinator(
                store,
                ContractLedgerRules.defaultContractLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
