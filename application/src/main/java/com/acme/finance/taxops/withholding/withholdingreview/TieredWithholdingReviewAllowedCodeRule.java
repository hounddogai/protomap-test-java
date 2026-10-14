package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredWithholdingReviewAllowedCodeRule(List<String> allowed) implements TieredWithholdingReviewRule {
    @Override
    public List<String> check(TieredWithholdingReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
