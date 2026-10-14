package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public final class LenientAccrualDigestRules {
    private LenientAccrualDigestRules() {}

    public static LenientAccrualDigestValidator defaultLenientAccrualDigestValidator() {
        return new LenientAccrualDigestValidator(
                new ArrayList<>(List.of(
                        new LenientAccrualDigestMinimumRangeRule(6.1, 1999.8),
                        new LenientAccrualDigestRequiredCodeRule("lenient accrual digest needs this field"),
                        new LenientAccrualDigestRequiredRegionRule("lenient accrual digest needs this field"),
                        new LenientAccrualDigestCurrencyLengthRule(120),
                        new LenientAccrualDigestCodePrefixRule("X"))));
    }
}
