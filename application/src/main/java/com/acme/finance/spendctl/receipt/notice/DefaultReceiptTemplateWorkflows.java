package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultReceiptTemplateWorkflows {
    private DefaultReceiptTemplateWorkflows() {}

    public static DefaultReceiptTemplateManager newDefaultReceiptTemplateManager(DefaultReceiptTemplateStore store, Clock clock) {
        return new DefaultReceiptTemplateManager(
                store,
                DefaultReceiptTemplateRules.defaultDefaultReceiptTemplateValidator(),
                clock,
                new ArrayList<>(),
                DefaultReceiptTemplateEngines.defaultDefaultReceiptTemplateEngine());
    }
}
