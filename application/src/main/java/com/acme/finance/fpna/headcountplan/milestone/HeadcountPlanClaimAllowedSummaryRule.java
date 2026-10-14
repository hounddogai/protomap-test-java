package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanClaimAllowedSummaryRule(List<String> allowed) implements HeadcountPlanClaimRule {
    @Override
    public List<String> check(HeadcountPlanClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is unknown", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
