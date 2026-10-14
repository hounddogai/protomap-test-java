package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAttestationDigestRules {
    private AdaptiveAttestationDigestRules() {}

    public static AdaptiveAttestationDigestValidator defaultAdaptiveAttestationDigestValidator() {
        return new AdaptiveAttestationDigestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAttestationDigestRequiredTitleRule("adaptive attestation digest needs a value"),
                        new AdaptiveAttestationDigestGraceDaysRangeRule(80, 86400),
                        new AdaptiveAttestationDigestLimitRangeRule(120, 255),
                        new AdaptiveAttestationDigestRequiredCodeRule("adaptive attestation digest needs this field"))));
    }
}
