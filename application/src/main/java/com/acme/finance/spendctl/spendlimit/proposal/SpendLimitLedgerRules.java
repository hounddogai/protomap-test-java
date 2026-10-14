package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitLedgerRules {
    private SpendLimitLedgerRules() {}

    public static SpendLimitLedgerValidator defaultSpendLimitLedgerValidator() {
        return new SpendLimitLedgerValidator(
                new ArrayList<>(List.of(
                        new SpendLimitLedgerCodeLengthRule(255),
                        new SpendLimitLedgerLabelLengthRule(32),
                        new SpendLimitLedgerQuantityRangeRule(80, 255),
                        new SpendLimitLedgerCostRangeRule(4.7, 941.8),
                        new SpendLimitLedgerValueDateRangeRule(1000, 3600),
                        new SpendLimitLedgerCodePrefixRule("ACM"))));
    }
}
