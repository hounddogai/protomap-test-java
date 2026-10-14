package com.acme.finance.taxops.taxlot.review;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotTemplateRules {
    private TaxLotTemplateRules() {}

    public static TaxLotTemplateValidator defaultTaxLotTemplateValidator() {
        return new TaxLotTemplateValidator(
                new ArrayList<>(List.of(
                        new TaxLotTemplateAllowedNameRule(new ArrayList<>(List.of("default", "regional", "primary"))),
                        new TaxLotTemplateNameLengthRule(255),
                        new TaxLotTemplateRequiredCodeRule("tax lot template needs a value"))));
    }
}
