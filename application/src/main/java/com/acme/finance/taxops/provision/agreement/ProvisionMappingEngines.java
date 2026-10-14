package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionMappingEngines {
    private ProvisionMappingEngines() {}

    public static ProvisionMappingEngine defaultProvisionMappingEngine(Registry flags) {
        return new ProvisionMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedProvisionMappingAdjuster(flags, "provision-mapping-tiered", 5.6),
                        new RoundingProvisionMappingAdjuster(0.5),
                        new CapProvisionMappingAdjuster(24408.0))),
                new ArrayList<>(),
                1.2,
                50800.6);
    }
}
