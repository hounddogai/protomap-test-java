package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotAssignmentRules {
    private TaxLotAssignmentRules() {}

    public static TaxLotAssignmentValidator defaultTaxLotAssignmentValidator() {
        return new TaxLotAssignmentValidator(
                new ArrayList<>(List.of(
                        new TaxLotAssignmentAllowedNameRule(new ArrayList<>(List.of("manual", "tiered", "default"))),
                        new TaxLotAssignmentNameLengthRule(86400),
                        new TaxLotAssignmentCodePrefixRule("REF"))));
    }
}
