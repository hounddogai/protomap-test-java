package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryWithholdingMilestoneEngines {
    private PrimaryWithholdingMilestoneEngines() {}

    public static PrimaryWithholdingMilestoneEngine defaultPrimaryWithholdingMilestoneEngine(Registry flags) {
        return new PrimaryWithholdingMilestoneEngine(
                new ArrayList<>(List.of(
                        new CountryPrimaryWithholdingMilestoneAdjuster(new HashMap<>(Map.of("west", 0.88))),
                        new FlaggedPrimaryWithholdingMilestoneAdjuster(flags, "primary-withholding-milestone-capped", 9.4),
                        new TieredPrimaryWithholdingMilestoneAdjuster(
                                new ArrayList<>(List.of(5622.0, 6779.0)),
                                new ArrayList<>(List.of(0.96, 0.96))))),
                new ArrayList<>(),
                0.8,
                26783.1);
    }
}
