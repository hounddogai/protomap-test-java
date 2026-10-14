package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredAllocationRollupAllowedLabelRule(List<String> allowed) implements TieredAllocationRollupRule {
    @Override
    public List<String> check(TieredAllocationRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
