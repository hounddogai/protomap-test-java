package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingProfileAllowedCodeRule(List<String> allowed) implements BillingProfileRule {
    @Override
    public List<String> check(BillingProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
