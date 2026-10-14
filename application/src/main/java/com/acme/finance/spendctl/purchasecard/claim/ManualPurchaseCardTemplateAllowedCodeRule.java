package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardTemplateAllowedCodeRule(
        List<String> allowed) implements ManualPurchaseCardTemplateRule {
    @Override
    public List<String> check(ManualPurchaseCardTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
