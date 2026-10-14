package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationWindowAllowedSourceRule(List<String> allowed) implements AllocationWindowRule {
    @Override
    public List<String> check(AllocationWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is not allowed", item.getSource())));
        }
        return new ArrayList<>();
    }
}
