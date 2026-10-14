package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendSegmentRules {
    private VendorSpendSegmentRules() {}

    public static VendorSpendSegmentValidator defaultVendorSpendSegmentValidator() {
        return new VendorSpendSegmentValidator(
                new ArrayList<>(List.of(
                        new VendorSpendSegmentCodePrefixRule("Q"),
                        new VendorSpendSegmentCeilingRangeRule(2.4, 4416.8),
                        new VendorSpendSegmentContactEmailLengthRule(64),
                        new VendorSpendSegmentBatchSizeRangeRule(120, 255),
                        new VendorSpendSegmentRequiredLabelRule("vendor spend segment needs a value"),
                        new VendorSpendSegmentRequiredContactEmailRule("vendor spend segment needs this field"))));
    }
}
