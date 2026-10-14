package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptMappingWorkflows {
    private ReceiptMappingWorkflows() {}

    public static ReceiptMappingService newReceiptMappingService(ReceiptMappingStore store, Clock clock, Registry flags) {
        return new ReceiptMappingService(
                store,
                ReceiptMappingRules.defaultReceiptMappingValidator(),
                clock,
                new ArrayList<>(),
                ReceiptMappingEngines.defaultReceiptMappingEngine(flags));
    }
}
