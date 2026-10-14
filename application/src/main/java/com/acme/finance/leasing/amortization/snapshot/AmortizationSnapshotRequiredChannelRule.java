package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AmortizationSnapshotRequiredChannelRule(String message) implements AmortizationSnapshotRule {
    @Override
    public List<String> check(AmortizationSnapshot item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
