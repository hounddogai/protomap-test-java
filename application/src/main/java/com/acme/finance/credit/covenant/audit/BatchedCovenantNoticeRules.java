package com.acme.finance.credit.covenant.audit;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCovenantNoticeRules {
    private BatchedCovenantNoticeRules() {}

    public static BatchedCovenantNoticeValidator defaultBatchedCovenantNoticeValidator() {
        return new BatchedCovenantNoticeValidator(
                new ArrayList<>(List.of(
                        new BatchedCovenantNoticeRequiredTimezoneRule("batched covenant notice needs a value"),
                        new BatchedCovenantNoticeQuantityRangeRule(16, 1000),
                        new BatchedCovenantNoticePhoneLengthRule(80),
                        new BatchedCovenantNoticeDiscountRangeRule(5.5, 1726.5),
                        new BatchedCovenantNoticeAllowedCodeRule(new ArrayList<>(List.of("strict"))))));
    }
}
