package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalDistributionProfileAllowedCodeRule(List<String> allowed) implements GlobalDistributionProfileRule {
    @Override
    public List<String> check(GlobalDistributionProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
