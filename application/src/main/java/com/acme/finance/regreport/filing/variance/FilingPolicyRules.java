package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public final class FilingPolicyRules {
    private FilingPolicyRules() {}

    public static FilingPolicyValidator defaultFilingPolicyValidator() {
        return new FilingPolicyValidator(
                new ArrayList<>(List.of(
                        new FilingPolicyRequiredCounterpartyRule("filing policy needs a value"),
                        new FilingPolicyCodePrefixRule("REF"),
                        new FilingPolicyMaximumRangeRule(7.6, 2226.6))));
    }
}
