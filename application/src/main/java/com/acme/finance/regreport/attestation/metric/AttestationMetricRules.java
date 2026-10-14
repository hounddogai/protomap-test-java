package com.acme.finance.regreport.attestation.metric;

import java.util.ArrayList;
import java.util.List;

public final class AttestationMetricRules {
    private AttestationMetricRules() {}

    public static AttestationMetricValidator defaultAttestationMetricValidator() {
        return new AttestationMetricValidator(
                new ArrayList<>(List.of(
                        new AttestationMetricRevisionRangeRule(1000, 3600),
                        new AttestationMetricRequiredLabelRule("attestation metric needs an entry"),
                        new AttestationMetricRequiredFiscalPeriodRule("attestation metric needs a value"),
                        new AttestationMetricCodePrefixRule("X"),
                        new AttestationMetricRequiredCountryRule("attestation metric needs a value"))));
    }
}
