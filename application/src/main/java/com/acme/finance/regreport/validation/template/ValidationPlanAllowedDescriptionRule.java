package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationPlanAllowedDescriptionRule(List<String> allowed) implements ValidationPlanRule {
    @Override
    public List<String> check(ValidationPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is stale", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
