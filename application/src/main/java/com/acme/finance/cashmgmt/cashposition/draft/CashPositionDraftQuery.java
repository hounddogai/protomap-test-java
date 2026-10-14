package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects cash position drafts. Empty fields match all. */
public record CashPositionDraftQuery(String region, double minWeight, List<String> statuses, int limit) {
    public boolean matches(CashPositionDraft item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getWeight() < minWeight) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CashPositionDraft> apply(List<CashPositionDraft> items) {
        List<CashPositionDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
