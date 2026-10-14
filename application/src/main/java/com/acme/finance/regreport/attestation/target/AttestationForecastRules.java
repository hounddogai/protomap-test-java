package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public final class AttestationForecastRules {
    private AttestationForecastRules() {}

    public static AttestationForecastValidator defaultAttestationForecastValidator() {
        return new AttestationForecastValidator(
                new ArrayList<>(List.of(
                        new AttestationForecastCodeLengthRule(16),
                        new AttestationForecastBookingDateRangeRule(86400, 86400),
                        new AttestationForecastNameLengthRule(64))));
    }
}
