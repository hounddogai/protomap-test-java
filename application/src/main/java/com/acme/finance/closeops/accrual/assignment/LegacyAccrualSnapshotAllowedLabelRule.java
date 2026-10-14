package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyAccrualSnapshotAllowedLabelRule(List<String> allowed) implements LegacyAccrualSnapshotRule {
    @Override
    public List<String> check(LegacyAccrualSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
