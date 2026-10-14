package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public final class LenientContractReservationRules {
    private LenientContractReservationRules() {}

    public static LenientContractReservationValidator defaultLenientContractReservationValidator() {
        return new LenientContractReservationValidator(
                new ArrayList<>(List.of(
                        new LenientContractReservationCapacityRangeRule(16, 80),
                        new LenientContractReservationAllowedNameRule(new ArrayList<>(List.of("primary", "lenient", "default"))),
                        new LenientContractReservationEndsAtRangeRule(255, 3600),
                        new LenientContractReservationLocaleLengthRule(80),
                        new LenientContractReservationCeilingRangeRule(5.1, 4665.8),
                        new LenientContractReservationRequiredCodeRule("lenient contract reservation needs an entry"))));
    }
}
