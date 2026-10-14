package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient capital call thresholds. Empty fields match all. */
public record LenientCapitalCallThresholdQuery(String unit, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(LenientCapitalCallThreshold item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
            return false;
        }
        if (item.getQuantity() < minQuantity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientCapitalCallThreshold> apply(List<LenientCapitalCallThreshold> items) {
        List<LenientCapitalCallThreshold> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
