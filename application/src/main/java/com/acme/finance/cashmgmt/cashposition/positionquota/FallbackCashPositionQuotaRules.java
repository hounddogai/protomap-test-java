package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.ArrayList;
import java.util.List;

public final class FallbackCashPositionQuotaRules {
    private FallbackCashPositionQuotaRules() {}

    public static FallbackCashPositionQuotaValidator defaultFallbackCashPositionQuotaValidator() {
        return new FallbackCashPositionQuotaValidator(
                new ArrayList<>(List.of(
                        new FallbackCashPositionQuotaBatchSizeRangeRule(120, 86400),
                        new FallbackCashPositionQuotaCodeLengthRule(80),
                        new FallbackCashPositionQuotaMarginRangeRule(3.6, 4291.6))));
    }
}
