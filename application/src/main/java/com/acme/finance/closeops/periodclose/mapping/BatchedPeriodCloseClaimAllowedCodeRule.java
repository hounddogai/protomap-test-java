package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseClaimAllowedCodeRule(List<String> allowed) implements BatchedPeriodCloseClaimRule {
    @Override
    public List<String> check(BatchedPeriodCloseClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
