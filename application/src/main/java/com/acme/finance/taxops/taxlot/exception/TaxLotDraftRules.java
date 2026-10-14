package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotDraftRules {
    private TaxLotDraftRules() {}

    public static TaxLotDraftValidator defaultTaxLotDraftValidator() {
        return new TaxLotDraftValidator(
                new ArrayList<>(List.of(
                        new TaxLotDraftCodePrefixRule("OPS"),
                        new TaxLotDraftRequiredNameRule("tax lot draft needs a value"),
                        new TaxLotDraftScoreRangeRule(1.0, 3291.2),
                        new TaxLotDraftNameLengthRule(86400),
                        new TaxLotDraftSourceLengthRule(16))));
    }
}
