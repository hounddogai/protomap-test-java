package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScoreAllowedExternalRefRule(List<String> allowed) implements PurchaseCardScoreRule {
    @Override
    public List<String> check(PurchaseCardScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is stale", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
