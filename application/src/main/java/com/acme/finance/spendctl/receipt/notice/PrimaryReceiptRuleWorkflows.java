package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryReceiptRuleWorkflows {
    private PrimaryReceiptRuleWorkflows() {}

    public static PrimaryReceiptRuleService newPrimaryReceiptRuleService(PrimaryReceiptRuleStore store, Clock clock, Registry flags) {
        return new PrimaryReceiptRuleService(
                store,
                PrimaryReceiptRuleRules.defaultPrimaryReceiptRuleValidator(),
                clock,
                new ArrayList<>(),
                PrimaryReceiptRuleEngines.defaultPrimaryReceiptRuleEngine(flags));
    }
}
