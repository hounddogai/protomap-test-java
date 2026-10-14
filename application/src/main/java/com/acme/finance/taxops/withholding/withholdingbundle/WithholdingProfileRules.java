package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingProfileRules {
    private WithholdingProfileRules() {}

    public static WithholdingProfileValidator defaultWithholdingProfileValidator() {
        return new WithholdingProfileValidator(
                new ArrayList<>(List.of(
                        new WithholdingProfileGraceDaysRangeRule(64, 255),
                        new WithholdingProfileAllowedLabelRule(new ArrayList<>(List.of("batched", "pending", "legacy"))),
                        new WithholdingProfileCodePrefixRule("OPS"),
                        new WithholdingProfileTitleLengthRule(16),
                        new WithholdingProfileRequiredCodeRule("withholding profile needs this field"))));
    }
}
