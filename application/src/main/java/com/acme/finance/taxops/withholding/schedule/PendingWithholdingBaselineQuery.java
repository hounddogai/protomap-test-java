package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending withholding baselines. Empty fields match all. */
public record PendingWithholdingBaselineQuery(String country, double minAmount, List<String> statuses, int limit) {
    public boolean matches(PendingWithholdingBaseline item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getAmount() < minAmount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<PendingWithholdingBaseline> apply(List<PendingWithholdingBaseline> items) {
        List<PendingWithholdingBaseline> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
