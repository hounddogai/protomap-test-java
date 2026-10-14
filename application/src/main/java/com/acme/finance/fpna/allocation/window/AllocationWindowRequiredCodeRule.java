package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationWindowRequiredCodeRule(String message) implements AllocationWindowRule {
    @Override
    public List<String> check(AllocationWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
