package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback capital call scores. Empty fields match all. */
public record FallbackCapitalCallScoreQuery(String label, double minScore, List<String> statuses, int limit) {
    public boolean matches(FallbackCapitalCallScore item) {
        if (!"".equals(label) && !Text.normalize(item.getLabel()).equals(Text.normalize(label))) {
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

    public List<FallbackCapitalCallScore> apply(List<FallbackCapitalCallScore> items) {
        List<FallbackCapitalCallScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
