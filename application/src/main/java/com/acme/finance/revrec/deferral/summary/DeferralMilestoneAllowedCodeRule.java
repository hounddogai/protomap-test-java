package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralMilestoneAllowedCodeRule(List<String> allowed) implements DeferralMilestoneRule {
    @Override
    public List<String> check(DeferralMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
