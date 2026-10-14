package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public record RollingFundSnapshotRequiredCodeRule(String message) implements RollingFundSnapshotRule {
    @Override
    public List<String> check(RollingFundSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
