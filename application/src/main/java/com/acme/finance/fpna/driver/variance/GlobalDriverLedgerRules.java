package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDriverLedgerRules {
    private GlobalDriverLedgerRules() {}

    public static GlobalDriverLedgerValidator defaultGlobalDriverLedgerValidator() {
        return new GlobalDriverLedgerValidator(
                new ArrayList<>(List.of(
                        new GlobalDriverLedgerRequiredCodeRule("global driver ledger needs an entry"),
                        new GlobalDriverLedgerFloorValueRangeRule(2.4, 4819.8),
                        new GlobalDriverLedgerAllowedTitleRule(new ArrayList<>(List.of("default", "primary"))),
                        new GlobalDriverLedgerRequiredChannelRule("global driver ledger needs an entry"),
                        new GlobalDriverLedgerRequiredFiscalPeriodRule("global driver ledger needs this field"),
                        new GlobalDriverLedgerTitleLengthRule(80))));
    }
}
