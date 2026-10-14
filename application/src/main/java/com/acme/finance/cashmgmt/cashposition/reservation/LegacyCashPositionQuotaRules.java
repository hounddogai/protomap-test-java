package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public final class LegacyCashPositionQuotaRules {
    private LegacyCashPositionQuotaRules() {}

    public static LegacyCashPositionQuotaValidator defaultLegacyCashPositionQuotaValidator() {
        return new LegacyCashPositionQuotaValidator(
                new ArrayList<>(List.of(
                        new LegacyCashPositionQuotaNameLengthRule(255),
                        new LegacyCashPositionQuotaCountryLengthRule(86400),
                        new LegacyCashPositionQuotaRequiredCodeRule("legacy cash position quota needs a value"))));
    }
}
