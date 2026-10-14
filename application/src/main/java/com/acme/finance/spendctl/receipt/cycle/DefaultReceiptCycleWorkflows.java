package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultReceiptCycleWorkflows {
    private DefaultReceiptCycleWorkflows() {}

    public static DefaultReceiptCycleManager newDefaultReceiptCycleManager(DefaultReceiptCycleStore store, Clock clock) {
        return new DefaultReceiptCycleManager(
                store,
                DefaultReceiptCycleRules.defaultDefaultReceiptCycleValidator(),
                clock,
                new ArrayList<>(),
                DefaultReceiptCycleEngines.defaultDefaultReceiptCycleEngine());
    }
}
