package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendSlotRules {
    private VendorSpendSlotRules() {}

    public static VendorSpendSlotValidator defaultVendorSpendSlotValidator() {
        return new VendorSpendSlotValidator(
                new ArrayList<>(List.of(
                        new VendorSpendSlotAllowedCodeRule(new ArrayList<>(List.of("seasonal", "lenient", "lenient"))),
                        new VendorSpendSlotCounterpartyLengthRule(1000),
                        new VendorSpendSlotRequiredLabelRule("vendor spend slot needs an entry"),
                        new VendorSpendSlotRequiredCounterpartyRule("vendor spend slot needs a value"))));
    }
}
