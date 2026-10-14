package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingWindowAllowedEntityCodeRule(List<String> allowed) implements BillingWindowRule {
    @Override
    public List<String> check(BillingWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is expired", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
