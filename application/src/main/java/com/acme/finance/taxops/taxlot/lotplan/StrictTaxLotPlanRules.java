package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public final class StrictTaxLotPlanRules {
    private StrictTaxLotPlanRules() {}

    public static StrictTaxLotPlanValidator defaultStrictTaxLotPlanValidator() {
        return new StrictTaxLotPlanValidator(
                new ArrayList<>(List.of(
                        new StrictTaxLotPlanRequiredOwnerIdRule("strict tax lot plan needs this field"),
                        new StrictTaxLotPlanRequiredLabelRule("strict tax lot plan needs this field"),
                        new StrictTaxLotPlanTaxRateRangeRule(6.3, 534.8),
                        new StrictTaxLotPlanTenorDaysRangeRule(80, 3600),
                        new StrictTaxLotPlanCostRangeRule(8.8, 2849.7),
                        new StrictTaxLotPlanLabelLengthRule(1000))));
    }
}
