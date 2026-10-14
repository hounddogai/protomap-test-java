package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseSummaryAllowedContactEmailRule(
        List<String> allowed) implements StrictPeriodCloseSummaryRule {
    @Override
    public List<String> check(StrictPeriodCloseSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is blocked", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
