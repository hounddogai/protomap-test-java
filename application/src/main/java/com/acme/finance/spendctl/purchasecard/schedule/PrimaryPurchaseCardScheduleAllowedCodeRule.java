package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardScheduleAllowedCodeRule(
        List<String> allowed) implements PrimaryPurchaseCardScheduleRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
