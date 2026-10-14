package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionAllocationAllowedCodeRule(
        List<String> allowed) implements BatchedCashPositionAllocationRule {
    @Override
    public List<String> check(BatchedCashPositionAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
