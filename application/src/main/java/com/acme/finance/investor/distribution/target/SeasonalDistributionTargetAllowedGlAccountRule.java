package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalDistributionTargetAllowedGlAccountRule(
        List<String> allowed) implements SeasonalDistributionTargetRule {
    @Override
    public List<String> check(SeasonalDistributionTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is duplicated", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
