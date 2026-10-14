package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUsePolicyRequiredSummaryRule(String message) implements RightOfUsePolicyRule {
    @Override
    public List<String> check(RightOfUsePolicy item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
