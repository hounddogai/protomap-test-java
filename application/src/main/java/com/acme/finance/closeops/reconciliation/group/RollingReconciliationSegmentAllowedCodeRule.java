package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingReconciliationSegmentAllowedCodeRule(
        List<String> allowed) implements RollingReconciliationSegmentRule {
    @Override
    public List<String> check(RollingReconciliationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
