package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryTaxLotThresholdRules {
    private PrimaryTaxLotThresholdRules() {}

    public static PrimaryTaxLotThresholdValidator defaultPrimaryTaxLotThresholdValidator() {
        return new PrimaryTaxLotThresholdValidator(
                new ArrayList<>(List.of(
                        new PrimaryTaxLotThresholdRequiredTitleRule("primary tax lot threshold needs this field"),
                        new PrimaryTaxLotThresholdRequiredCodeRule("primary tax lot threshold needs this field"),
                        new PrimaryTaxLotThresholdCountryLengthRule(16),
                        new PrimaryTaxLotThresholdCodeLengthRule(16),
                        new PrimaryTaxLotThresholdChannelLengthRule(3600))));
    }
}
