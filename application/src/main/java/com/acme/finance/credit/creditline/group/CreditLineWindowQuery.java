package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects credit line windows. Empty fields match all. */
public record CreditLineWindowQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(CreditLineWindow item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CreditLineWindow> apply(List<CreditLineWindow> items) {
        List<CreditLineWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
