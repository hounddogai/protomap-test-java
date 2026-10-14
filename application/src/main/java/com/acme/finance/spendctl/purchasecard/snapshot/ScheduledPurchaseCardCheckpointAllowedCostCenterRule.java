package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardCheckpointAllowedCostCenterRule(
        List<String> allowed) implements ScheduledPurchaseCardCheckpointRule {
    @Override
    public List<String> check(ScheduledPurchaseCardCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is inconsistent", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
