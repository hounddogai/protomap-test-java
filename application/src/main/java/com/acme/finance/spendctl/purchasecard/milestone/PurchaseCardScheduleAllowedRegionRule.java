package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScheduleAllowedRegionRule(List<String> allowed) implements PurchaseCardScheduleRule {
    @Override
    public List<String> check(PurchaseCardSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is stale", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
