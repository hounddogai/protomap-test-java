package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingReviewAllowedLabelRule(List<String> allowed) implements WithholdingReviewRule {
    @Override
    public List<String> check(WithholdingReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
