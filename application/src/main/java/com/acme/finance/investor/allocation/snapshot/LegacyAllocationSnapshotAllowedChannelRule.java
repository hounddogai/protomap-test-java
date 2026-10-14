package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationSnapshotAllowedChannelRule(List<String> allowed) implements LegacyAllocationSnapshotRule {
    @Override
    public List<String> check(LegacyAllocationSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is inconsistent", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
