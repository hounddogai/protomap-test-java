package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionAuditEngines {
    private ProvisionAuditEngines() {}

    public static ProvisionAuditEngine defaultProvisionAuditEngine(Registry flags) {
        return new ProvisionAuditEngine(
                new ArrayList<>(List.of(
                        new PercentProvisionAuditAdjuster(-9.3),
                        new LabelProvisionAuditAdjuster(new HashMap<>(Map.of("east", 1.06, "online", 0.89))),
                        new FlaggedProvisionAuditAdjuster(flags, "provision-audit-regional", -2.8),
                        new CapProvisionAuditAdjuster(32086.0))),
                new ArrayList<>(),
                3.0,
                8207.8);
    }
}
