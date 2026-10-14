package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalAllocationExceptionAllowedNameRule(
        List<String> allowed) implements SeasonalAllocationExceptionRule {
    @Override
    public List<String> check(SeasonalAllocationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
