package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public final class TieredNexusProfileRules {
    private TieredNexusProfileRules() {}

    public static TieredNexusProfileValidator defaultTieredNexusProfileValidator() {
        return new TieredNexusProfileValidator(
                new ArrayList<>(List.of(
                        new TieredNexusProfileAllowedLabelRule(new ArrayList<>(List.of("legacy"))),
                        new TieredNexusProfilePrincipalRangeRule(5.6, 1009.0),
                        new TieredNexusProfileRequiredLabelRule("tiered nexus profile needs this field"))));
    }
}
