package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyHeadcountPlanQuotaRules {
    private LegacyHeadcountPlanQuotaRules() {}

    public static LegacyHeadcountPlanQuotaValidator defaultLegacyHeadcountPlanQuotaValidator() {
        return new LegacyHeadcountPlanQuotaValidator(
                new ArrayList<>(List.of(
                        new LegacyHeadcountPlanQuotaCostRangeRule(6.0, 4850.3),
                        new LegacyHeadcountPlanQuotaRequiredCurrencyRule("legacy headcount plan quota needs a value"),
                        new LegacyHeadcountPlanQuotaRequiredInvoiceRefRule("legacy headcount plan quota needs an entry"),
                        new LegacyHeadcountPlanQuotaArchivedGuardRule(4.9))));
    }
}
