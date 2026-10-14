package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationExceptionAllowedSourceRule(
        List<String> allowed) implements PrimaryAllocationExceptionRule {
    @Override
    public List<String> check(PrimaryAllocationException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is not allowed", item.getSource())));
        }
        return new ArrayList<>();
    }
}
