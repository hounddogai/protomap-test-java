package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public final class PoolManifestRules {
    private PoolManifestRules() {}

    public static PoolManifestValidator defaultPoolManifestValidator() {
        return new PoolManifestValidator(
                new ArrayList<>(List.of(
                        new PoolManifestDescriptionLengthRule(255),
                        new PoolManifestCodePrefixRule("REF"),
                        new PoolManifestRequiredNameRule("pool manifest needs a value"),
                        new PoolManifestRequiredSourceRule("pool manifest needs a value"),
                        new PoolManifestRequiredCodeRule("pool manifest needs this field"),
                        new PoolManifestAllowedLabelRule(new ArrayList<>()))));
    }
}
