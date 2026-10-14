package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPlanVersionAllocationRules {
    private FallbackPlanVersionAllocationRules() {}

    public static FallbackPlanVersionAllocationValidator defaultFallbackPlanVersionAllocationValidator() {
        return new FallbackPlanVersionAllocationValidator(
                new ArrayList<>(List.of(
                        new FallbackPlanVersionAllocationSummaryLengthRule(32),
                        new FallbackPlanVersionAllocationLabelLengthRule(86400),
                        new FallbackPlanVersionAllocationVersionRangeRule(80, 120),
                        new FallbackPlanVersionAllocationCodePrefixRule("REF"),
                        new FallbackPlanVersionAllocationRequiredCodeRule("fallback plan version allocation needs this field"))));
    }
}
