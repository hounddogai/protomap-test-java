package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardReviewAllowedLocaleRule(
        List<String> allowed) implements SeasonalPurchaseCardReviewRule {
    @Override
    public List<String> check(SeasonalPurchaseCardReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is blocked", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
