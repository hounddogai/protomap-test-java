package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractTargetRules {
    private LenientContractTargetRules() {}

    public static LenientContractTargetValidator defaultLenientContractTargetValidator() {
        return new LenientContractTargetValidator(
                new ArrayList<>(List.of(
                        new LenientContractTargetBookingDateRangeRule(32, 120),
                        new LenientContractTargetRequiredLocaleRule("lenient contract target needs an entry"),
                        new LenientContractTargetLocaleLengthRule(3600),
                        new LenientContractTargetRequiredNameRule("lenient contract target needs this field"))));
    }
}
