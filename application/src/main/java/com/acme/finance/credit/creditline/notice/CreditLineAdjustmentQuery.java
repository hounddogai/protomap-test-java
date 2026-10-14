package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects credit line adjustments. Empty fields match all. */
public record CreditLineAdjustmentQuery(String country, int minBatchSize, List<String> statuses, int limit) {
    public boolean matches(CreditLineAdjustment item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getBatchSize() < minBatchSize) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CreditLineAdjustment> apply(List<CreditLineAdjustment> items) {
        List<CreditLineAdjustment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
