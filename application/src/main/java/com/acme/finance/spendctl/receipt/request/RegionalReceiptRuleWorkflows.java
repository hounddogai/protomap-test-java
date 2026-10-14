package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalReceiptRuleWorkflows {
    private RegionalReceiptRuleWorkflows() {}

    public static RegionalReceiptRuleCoordinator newRegionalReceiptRuleCoordinator(RegionalReceiptRuleStore store, Clock clock, Registry flags) {
        return new RegionalReceiptRuleCoordinator(
                store,
                RegionalReceiptRuleRules.defaultRegionalReceiptRuleValidator(),
                clock,
                new ArrayList<>(),
                RegionalReceiptRuleEngines.defaultRegionalReceiptRuleEngine(flags));
    }
}
