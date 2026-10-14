package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotScoreRules {
    private TaxLotScoreRules() {}

    public static TaxLotScoreValidator defaultTaxLotScoreValidator() {
        return new TaxLotScoreValidator(
                new ArrayList<>(List.of(
                        new TaxLotScoreRequiredLabelRule("tax lot score needs a value"),
                        new TaxLotScoreAllowedCounterpartyRule(new ArrayList<>(List.of("seasonal", "rolling", "manual"))),
                        new TaxLotScoreCreatedAtRangeRule(64, 80),
                        new TaxLotScoreLabelLengthRule(120),
                        new TaxLotScoreRequiredCounterpartyRule("tax lot score needs an entry"))));
    }
}
