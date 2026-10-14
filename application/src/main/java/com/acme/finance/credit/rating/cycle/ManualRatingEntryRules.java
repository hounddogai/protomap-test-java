package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ManualRatingEntryRules {
    private ManualRatingEntryRules() {}

    public static ManualRatingEntryValidator defaultManualRatingEntryValidator() {
        return new ManualRatingEntryValidator(
                new ArrayList<>(List.of(
                        new ManualRatingEntryRequiredCounterpartyRule("manual rating entry needs an entry"),
                        new ManualRatingEntryApprovalLimitRangeRule(1.1, 4741.5),
                        new ManualRatingEntryDiscountRangeRule(2.5, 620.0))));
    }
}
