package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalTaxReturnTemplateRules {
    private SeasonalTaxReturnTemplateRules() {}

    public static SeasonalTaxReturnTemplateValidator defaultSeasonalTaxReturnTemplateValidator() {
        return new SeasonalTaxReturnTemplateValidator(
                new ArrayList<>(List.of(
                        new SeasonalTaxReturnTemplateExternalRefLengthRule(64),
                        new SeasonalTaxReturnTemplateRegionLengthRule(1000),
                        new SeasonalTaxReturnTemplateCodeLengthRule(16),
                        new SeasonalTaxReturnTemplateRequiredRegionRule("seasonal tax return template needs a value"),
                        new SeasonalTaxReturnTemplateFloorValueRangeRule(3.0, 2248.6))));
    }
}
