package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ContractNoticeWorkflows {
    private ContractNoticeWorkflows() {}

    public static ContractNoticeManager newContractNoticeManager(ContractNoticeStore store, Clock clock) {
        return new ContractNoticeManager(
                store,
                ContractNoticeRules.defaultContractNoticeValidator(),
                clock,
                new ArrayList<>());
    }
}
