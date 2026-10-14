package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachTemplateAllowedCodeRule(List<String> allowed) implements PolicyBreachTemplateRule {
    @Override
    public List<String> check(PolicyBreachTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
