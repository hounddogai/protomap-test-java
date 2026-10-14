package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered withholding reviews. Empty fields match all. */
public record TieredWithholdingReviewQuery(String country, double minTaxRate, List<String> statuses, int limit) {
    public boolean matches(TieredWithholdingReview item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getTaxRate() < minTaxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredWithholdingReview> apply(List<TieredWithholdingReview> items) {
        List<TieredWithholdingReview> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
