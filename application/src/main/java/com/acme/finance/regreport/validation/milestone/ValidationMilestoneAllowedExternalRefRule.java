package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationMilestoneAllowedExternalRefRule(List<String> allowed) implements ValidationMilestoneRule {
    @Override
    public List<String> check(ValidationMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is blocked", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
