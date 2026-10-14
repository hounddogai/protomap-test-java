package com.acme.finance.taxops.provision.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionPolicyEngines {
    private ProvisionPolicyEngines() {}

    public static ProvisionPolicyEngine defaultProvisionPolicyEngine() {
        return new ProvisionPolicyEngine(
                new ArrayList<>(List.of(
                        new RoundingProvisionPolicyAdjuster(1.0),
                        new TitleProvisionPolicyAdjuster(new HashMap<>(Map.of("east", 0.81))),
                        new CapProvisionPolicyAdjuster(16464.0),
                        new PercentProvisionPolicyAdjuster(-24.3))),
                new ArrayList<>(),
                4.5,
                19749.4);
    }
}
