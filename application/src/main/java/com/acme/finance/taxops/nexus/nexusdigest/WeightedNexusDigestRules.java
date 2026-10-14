package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class WeightedNexusDigestRules {
    private WeightedNexusDigestRules() {}

    public static WeightedNexusDigestValidator defaultWeightedNexusDigestValidator() {
        return new WeightedNexusDigestValidator(
                new ArrayList<>(List.of(
                        new WeightedNexusDigestExternalRefLengthRule(1000),
                        new WeightedNexusDigestCodePrefixRule("REF"),
                        new WeightedNexusDigestRequiredCodeRule("weighted nexus digest needs an entry"),
                        new WeightedNexusDigestNameLengthRule(80),
                        new WeightedNexusDigestMarginRangeRule(8.2, 4507.9))));
    }
}
