package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationPolicyEngines {
    private ValidationPolicyEngines() {}

    public static ValidationPolicyEngine defaultValidationPolicyEngine() {
        return new ValidationPolicyEngine(
                new ArrayList<>(List.of(
                        new CapValidationPolicyAdjuster(44873.0),
                        new PercentValidationPolicyAdjuster(-14.6),
                        new CountryValidationPolicyAdjuster(new HashMap<>(Map.of("south", 1.11))))),
                new ArrayList<>(),
                5.0,
                31905.7);
    }
}
