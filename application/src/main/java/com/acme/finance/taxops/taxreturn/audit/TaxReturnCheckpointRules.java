package com.acme.finance.taxops.taxreturn.audit;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnCheckpointRules {
    private TaxReturnCheckpointRules() {}

    public static TaxReturnCheckpointValidator defaultTaxReturnCheckpointValidator() {
        return new TaxReturnCheckpointValidator(
                new ArrayList<>(List.of(
                        new TaxReturnCheckpointFloorValueRangeRule(5.8, 4784.5),
                        new TaxReturnCheckpointRevisionRangeRule(255, 3600),
                        new TaxReturnCheckpointNameLengthRule(255),
                        new TaxReturnCheckpointCodeLengthRule(16),
                        new TaxReturnCheckpointDiscountRangeRule(2.9, 4479.9))));
    }
}
