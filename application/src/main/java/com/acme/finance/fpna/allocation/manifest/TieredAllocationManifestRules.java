package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class TieredAllocationManifestRules {
    private TieredAllocationManifestRules() {}

    public static TieredAllocationManifestValidator defaultTieredAllocationManifestValidator() {
        return new TieredAllocationManifestValidator(
                new ArrayList<>(List.of(
                        new TieredAllocationManifestRevisionRangeRule(64, 255),
                        new TieredAllocationManifestCodeLengthRule(255),
                        new TieredAllocationManifestRequiredLabelRule("tiered allocation manifest needs this field"),
                        new TieredAllocationManifestAllowedLabelRule(new ArrayList<>(List.of("lenient", "global", "batched"))),
                        new TieredAllocationManifestCapacityRangeRule(16, 255),
                        new TieredAllocationManifestNameLengthRule(64))));
    }
}
