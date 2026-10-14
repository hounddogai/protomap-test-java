package com.acme.finance.fpna.allocation.rollup;

import java.util.ArrayList;
import java.util.List;

public record TieredAllocationRollupRequiredCodeRule(String message) implements TieredAllocationRollupRule {
    @Override
    public List<String> check(TieredAllocationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
