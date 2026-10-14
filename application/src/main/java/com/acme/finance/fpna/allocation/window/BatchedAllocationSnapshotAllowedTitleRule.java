package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationSnapshotAllowedTitleRule(List<String> allowed) implements BatchedAllocationSnapshotRule {
    @Override
    public List<String> check(BatchedAllocationSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
