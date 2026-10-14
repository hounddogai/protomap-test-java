package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnReviewAllowedLabelRule(List<String> allowed) implements LegacyTaxReturnReviewRule {
    @Override
    public List<String> check(LegacyTaxReturnReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
