package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalSpendLimitManifestAllowedNameRule(
        List<String> allowed) implements RegionalSpendLimitManifestRule {
    @Override
    public List<String> check(RegionalSpendLimitManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
