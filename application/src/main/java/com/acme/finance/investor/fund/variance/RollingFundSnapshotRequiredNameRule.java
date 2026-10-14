package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingFundSnapshotRequiredNameRule(String message) implements RollingFundSnapshotRule {
    @Override
    public List<String> check(RollingFundSnapshot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
