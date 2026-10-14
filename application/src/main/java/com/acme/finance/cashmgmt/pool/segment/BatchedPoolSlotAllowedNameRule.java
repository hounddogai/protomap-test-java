package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPoolSlotAllowedNameRule(List<String> allowed) implements BatchedPoolSlotRule {
    @Override
    public List<String> check(BatchedPoolSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
