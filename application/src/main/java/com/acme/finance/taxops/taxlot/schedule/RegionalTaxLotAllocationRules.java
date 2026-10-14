package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxLotAllocationRules {
    private RegionalTaxLotAllocationRules() {}

    public static RegionalTaxLotAllocationValidator defaultRegionalTaxLotAllocationValidator() {
        return new RegionalTaxLotAllocationValidator(
                new ArrayList<>(List.of(
                        new RegionalTaxLotAllocationRequiredCodeRule("regional tax lot allocation needs this field"),
                        new RegionalTaxLotAllocationRequiredNameRule("regional tax lot allocation needs this field"),
                        new RegionalTaxLotAllocationRequiredPhoneRule("regional tax lot allocation needs this field"),
                        new RegionalTaxLotAllocationChecksumLengthRule(80),
                        new RegionalTaxLotAllocationRequiredChecksumRule("regional tax lot allocation needs a value"))));
    }
}
