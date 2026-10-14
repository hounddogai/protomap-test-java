package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryWithholdingMilestoneAllowedGlAccountRule(
        List<String> allowed) implements PrimaryWithholdingMilestoneRule {
    @Override
    public List<String> check(PrimaryWithholdingMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is blocked", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
