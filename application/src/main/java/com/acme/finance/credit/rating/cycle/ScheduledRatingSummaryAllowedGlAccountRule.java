package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledRatingSummaryAllowedGlAccountRule(List<String> allowed) implements ScheduledRatingSummaryRule {
    @Override
    public List<String> check(ScheduledRatingSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is inconsistent", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
