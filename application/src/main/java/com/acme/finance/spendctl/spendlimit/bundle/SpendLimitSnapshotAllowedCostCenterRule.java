package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitSnapshotAllowedCostCenterRule(List<String> allowed) implements SpendLimitSnapshotRule {
    @Override
    public List<String> check(SpendLimitSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is out of range", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
