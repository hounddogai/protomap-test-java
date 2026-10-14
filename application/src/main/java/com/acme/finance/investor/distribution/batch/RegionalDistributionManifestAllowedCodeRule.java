package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionManifestAllowedCodeRule(
        List<String> allowed) implements RegionalDistributionManifestRule {
    @Override
    public List<String> check(RegionalDistributionManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
