package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionPlanEngines {
    private ProvisionPlanEngines() {}

    public static ProvisionPlanEngine defaultProvisionPlanEngine(Registry flags) {
        return new ProvisionPlanEngine(
                new ArrayList<>(List.of(
                        new RoundingProvisionPlanAdjuster(0.05),
                        new FlaggedProvisionPlanAdjuster(flags, "provision-plan-rolling", -0.5),
                        new ProvisionPlanValueDateOffsetAdjuster(1.75))),
                new ArrayList<>(),
                3.8,
                9839.7);
    }
}
