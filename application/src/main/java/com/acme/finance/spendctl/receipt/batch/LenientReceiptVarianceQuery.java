package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient receipt variances. Empty fields match all. */
public record LenientReceiptVarianceQuery(String segment, double minMargin, List<String> statuses, int limit) {
    public boolean matches(LenientReceiptVariance item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientReceiptVariance> apply(List<LenientReceiptVariance> items) {
        List<LenientReceiptVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
