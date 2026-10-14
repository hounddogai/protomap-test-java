package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotDraftRules {
    private PendingTaxLotDraftRules() {}

    public static PendingTaxLotDraftValidator defaultPendingTaxLotDraftValidator() {
        return new PendingTaxLotDraftValidator(
                new ArrayList<>(List.of(
                        new PendingTaxLotDraftNameLengthRule(16),
                        new PendingTaxLotDraftTenorDaysRangeRule(16, 120),
                        new PendingTaxLotDraftRequiredCodeRule("pending tax lot draft needs this field"),
                        new PendingTaxLotDraftStartsAtRangeRule(120, 86400))));
    }
}
