package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ReceiptEstimateWorkflows {
    private ReceiptEstimateWorkflows() {}

    public static ReceiptEstimateService newReceiptEstimateService(ReceiptEstimateStore store, Clock clock, Registry flags) {
        return new ReceiptEstimateService(
                store,
                ReceiptEstimateRules.defaultReceiptEstimateValidator(),
                clock,
                new ArrayList<>(),
                ReceiptEstimateEngines.defaultReceiptEstimateEngine(flags));
    }
}
