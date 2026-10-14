package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPoolManifestRules {
    private LegacyPoolManifestRules() {}

    public static LegacyPoolManifestValidator defaultLegacyPoolManifestValidator() {
        return new LegacyPoolManifestValidator(
                new ArrayList<>(List.of(
                        new LegacyPoolManifestQuantityRangeRule(80, 120),
                        new LegacyPoolManifestAttemptsRangeRule(32, 120),
                        new LegacyPoolManifestRequiredCodeRule("legacy pool manifest needs a value"),
                        new LegacyPoolManifestCodePrefixRule("OPS"),
                        new LegacyPoolManifestLimitRangeRule(80, 1000))));
    }
}
