package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMilestoneAllowedCodeRule(List<String> allowed) implements StatutoryReturnMilestoneRule {
    @Override
    public List<String> check(StatutoryReturnMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
