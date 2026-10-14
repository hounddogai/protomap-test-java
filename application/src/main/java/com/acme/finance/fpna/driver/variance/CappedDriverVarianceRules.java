package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public final class CappedDriverVarianceRules {
    private CappedDriverVarianceRules() {}

    public static CappedDriverVarianceValidator defaultCappedDriverVarianceValidator() {
        return new CappedDriverVarianceValidator(
                new ArrayList<>(List.of(
                        new CappedDriverVariancePhoneLengthRule(3600),
                        new CappedDriverVarianceRequiredPhoneRule("capped driver variance needs a value"),
                        new CappedDriverVarianceRequiredCodeRule("capped driver variance needs a value"))));
    }
}
