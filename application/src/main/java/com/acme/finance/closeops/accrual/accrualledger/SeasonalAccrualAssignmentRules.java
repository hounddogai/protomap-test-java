package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAccrualAssignmentRules {
    private SeasonalAccrualAssignmentRules() {}

    public static SeasonalAccrualAssignmentValidator defaultSeasonalAccrualAssignmentValidator() {
        return new SeasonalAccrualAssignmentValidator(
                new ArrayList<>(List.of(
                        new SeasonalAccrualAssignmentBookingDateRangeRule(1000, 86400),
                        new SeasonalAccrualAssignmentRequiredTitleRule("seasonal accrual assignment needs an entry"),
                        new SeasonalAccrualAssignmentCodePrefixRule("Q"),
                        new SeasonalAccrualAssignmentRequiredContactEmailRule("seasonal accrual assignment needs this field"))));
    }
}
