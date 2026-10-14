package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public final class FilingLedgerRules {
    private FilingLedgerRules() {}

    public static FilingLedgerValidator defaultFilingLedgerValidator() {
        return new FilingLedgerValidator(
                new ArrayList<>(List.of(
                        new FilingLedgerCostRangeRule(0.2, 965.4),
                        new FilingLedgerRequiredTitleRule("filing ledger needs a value"),
                        new FilingLedgerRegionLengthRule(16),
                        new FilingLedgerRequiredRegionRule("filing ledger needs an entry"),
                        new FilingLedgerSummaryLengthRule(120),
                        new FilingLedgerAllowedNameRule(new ArrayList<>(List.of("seasonal"))))));
    }
}
