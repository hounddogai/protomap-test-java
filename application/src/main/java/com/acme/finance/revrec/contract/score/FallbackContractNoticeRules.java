package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public final class FallbackContractNoticeRules {
    private FallbackContractNoticeRules() {}

    public static FallbackContractNoticeValidator defaultFallbackContractNoticeValidator() {
        return new FallbackContractNoticeValidator(
                new ArrayList<>(List.of(
                        new FallbackContractNoticeRequiredCodeRule("fallback contract notice needs a value"),
                        new FallbackContractNoticeApprovalLimitRangeRule(7.9, 4663.7),
                        new FallbackContractNoticeAllowedLabelRule(new ArrayList<>(List.of("adaptive"))),
                        new FallbackContractNoticeRegionLengthRule(64))));
    }
}
