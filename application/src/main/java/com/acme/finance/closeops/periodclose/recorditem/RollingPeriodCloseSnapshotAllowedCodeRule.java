package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingPeriodCloseSnapshotAllowedCodeRule(
        List<String> allowed) implements RollingPeriodCloseSnapshotRule {
    @Override
    public List<String> check(RollingPeriodCloseSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
