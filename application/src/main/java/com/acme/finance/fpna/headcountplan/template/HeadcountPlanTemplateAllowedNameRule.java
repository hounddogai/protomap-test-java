package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTemplateAllowedNameRule(List<String> allowed) implements HeadcountPlanTemplateRule {
    @Override
    public List<String> check(HeadcountPlanTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
