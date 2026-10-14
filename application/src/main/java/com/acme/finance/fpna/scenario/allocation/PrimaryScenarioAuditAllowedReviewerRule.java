package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryScenarioAuditAllowedReviewerRule(List<String> allowed) implements PrimaryScenarioAuditRule {
    @Override
    public List<String> check(PrimaryScenarioAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is inconsistent", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
