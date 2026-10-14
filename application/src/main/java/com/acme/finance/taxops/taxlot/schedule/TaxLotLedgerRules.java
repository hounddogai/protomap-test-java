package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotLedgerRules {
    private TaxLotLedgerRules() {}

    public static TaxLotLedgerValidator defaultTaxLotLedgerValidator() {
        return new TaxLotLedgerValidator(
                new ArrayList<>(List.of(
                        new TaxLotLedgerQuantityRangeRule(255, 86400),
                        new TaxLotLedgerAllowedLabelRule(new ArrayList<>(List.of("seasonal", "rolling"))),
                        new TaxLotLedgerCodePrefixRule("Q"),
                        new TaxLotLedgerAttemptsRangeRule(16, 1000))));
    }
}
