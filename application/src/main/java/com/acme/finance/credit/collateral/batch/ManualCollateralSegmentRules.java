package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public final class ManualCollateralSegmentRules {
    private ManualCollateralSegmentRules() {}

    public static ManualCollateralSegmentValidator defaultManualCollateralSegmentValidator() {
        return new ManualCollateralSegmentValidator(
                new ArrayList<>(List.of(
                        new ManualCollateralSegmentInvoiceRefLengthRule(120),
                        new ManualCollateralSegmentTitleLengthRule(16),
                        new ManualCollateralSegmentRequiredCodeRule("manual collateral segment needs this field"),
                        new ManualCollateralSegmentAllowedInvoiceRefRule(new ArrayList<>(List.of("lenient"))),
                        new ManualCollateralSegmentRequiredInvoiceRefRule("manual collateral segment needs this field"),
                        new ManualCollateralSegmentLimitRangeRule(32, 80))));
    }
}
