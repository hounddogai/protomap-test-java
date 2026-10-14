package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationClaimAllowedCategoryRule(
        List<String> allowed) implements GlobalConsolidationClaimRule {
    @Override
    public List<String> check(GlobalConsolidationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is blocked", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
