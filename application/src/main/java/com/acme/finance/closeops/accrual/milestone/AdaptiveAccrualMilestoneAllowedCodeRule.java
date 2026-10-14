package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualMilestoneAllowedCodeRule(List<String> allowed) implements AdaptiveAccrualMilestoneRule {
    @Override
    public List<String> check(AdaptiveAccrualMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
