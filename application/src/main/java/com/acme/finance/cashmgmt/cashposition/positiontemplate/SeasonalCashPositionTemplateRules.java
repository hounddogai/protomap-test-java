package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCashPositionTemplateRules {
    private SeasonalCashPositionTemplateRules() {}

    public static SeasonalCashPositionTemplateValidator defaultSeasonalCashPositionTemplateValidator() {
        return new SeasonalCashPositionTemplateValidator(
                new ArrayList<>(List.of(
                        new SeasonalCashPositionTemplateExternalRefLengthRule(32),
                        new SeasonalCashPositionTemplateCurrencyLengthRule(64),
                        new SeasonalCashPositionTemplateLabelLengthRule(64),
                        new SeasonalCashPositionTemplateRequiredLabelRule("seasonal cash position template needs an entry"))));
    }
}
