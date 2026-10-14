package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationAdjustmentAllowedChannelRule(
        List<String> allowed) implements PrimaryAllocationAdjustmentRule {
    @Override
    public List<String> check(PrimaryAllocationAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is missing", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
