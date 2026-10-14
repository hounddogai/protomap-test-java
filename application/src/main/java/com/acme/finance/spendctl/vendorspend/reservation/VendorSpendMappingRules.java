package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendMappingRules {
    private VendorSpendMappingRules() {}

    public static VendorSpendMappingValidator defaultVendorSpendMappingValidator() {
        return new VendorSpendMappingValidator(
                new ArrayList<>(List.of(
                        new VendorSpendMappingRequiredNameRule("vendor spend mapping needs an entry"),
                        new VendorSpendMappingRequiredLabelRule("vendor spend mapping needs a value"),
                        new VendorSpendMappingAllowedLabelRule(new ArrayList<>(List.of("weighted"))))));
    }
}
