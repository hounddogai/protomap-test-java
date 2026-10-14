package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive capital call windows. Empty fields match all. */
public record AdaptiveCapitalCallWindowQuery(String title, double minAmount, List<String> statuses, int limit) {
    public boolean matches(AdaptiveCapitalCallWindow item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<AdaptiveCapitalCallWindow> apply(List<AdaptiveCapitalCallWindow> items) {
        List<AdaptiveCapitalCallWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
