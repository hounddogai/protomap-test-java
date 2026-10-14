package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastAuditAllowedReviewerRule(List<String> allowed) implements ForecastAuditRule {
    @Override
    public List<String> check(ForecastAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is below minimum", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
