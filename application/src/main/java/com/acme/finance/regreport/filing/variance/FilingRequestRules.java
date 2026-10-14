package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public final class FilingRequestRules {
    private FilingRequestRules() {}

    public static FilingRequestValidator defaultFilingRequestValidator() {
        return new FilingRequestValidator(
                new ArrayList<>(List.of(
                        new FilingRequestCostCenterLengthRule(1000),
                        new FilingRequestRequiredCostCenterRule("filing request needs a value"),
                        new FilingRequestRequiredChecksumRule("filing request needs an entry"),
                        new FilingRequestAllowedLabelRule(new ArrayList<>(List.of("seasonal", "strict"))),
                        new FilingRequestChecksumLengthRule(80))));
    }
}
