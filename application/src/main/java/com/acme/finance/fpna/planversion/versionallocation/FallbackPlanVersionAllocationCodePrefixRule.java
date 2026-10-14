package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackPlanVersionAllocationCodePrefixRule(String prefix) implements FallbackPlanVersionAllocationRule {
    @Override
    public List<String> check(FallbackPlanVersionAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
