package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global cash position drafts. Empty fields match all. */
public record GlobalCashPositionDraftQuery(String segment, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(GlobalCashPositionDraft item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalCashPositionDraft> apply(List<GlobalCashPositionDraft> items) {
        List<GlobalCashPositionDraft> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
