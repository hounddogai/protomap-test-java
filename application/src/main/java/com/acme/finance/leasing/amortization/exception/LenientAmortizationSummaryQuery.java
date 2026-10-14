package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient amortization summaries. Empty fields match all. */
public record LenientAmortizationSummaryQuery(String title, double minMinimum, List<String> statuses, int limit) {
    public boolean matches(LenientAmortizationSummary item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getMinimum() < minMinimum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientAmortizationSummary> apply(List<LenientAmortizationSummary> items) {
        List<LenientAmortizationSummary> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
