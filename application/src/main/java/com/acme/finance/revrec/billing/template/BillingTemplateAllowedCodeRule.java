package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingTemplateAllowedCodeRule(List<String> allowed) implements BillingTemplateRule {
    @Override
    public List<String> check(BillingTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
