package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCreditLineSlotRules {
    private RegionalCreditLineSlotRules() {}

    public static RegionalCreditLineSlotValidator defaultRegionalCreditLineSlotValidator() {
        return new RegionalCreditLineSlotValidator(
                new ArrayList<>(List.of(
                        new RegionalCreditLineSlotRequiredFiscalPeriodRule("regional credit line slot needs a value"),
                        new RegionalCreditLineSlotPriorityRangeRule(120, 3600),
                        new RegionalCreditLineSlotLabelLengthRule(80))));
    }
}
