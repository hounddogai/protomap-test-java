package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped receipt scores. Empty fields match all. */
public record CappedReceiptScoreQuery(String region, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(CappedReceiptScore item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedReceiptScore> apply(List<CappedReceiptScore> items) {
        List<CappedReceiptScore> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
