package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalWithholdingMilestoneAllowedCodeRule(
        List<String> allowed) implements SeasonalWithholdingMilestoneRule {
    @Override
    public List<String> check(SeasonalWithholdingMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
