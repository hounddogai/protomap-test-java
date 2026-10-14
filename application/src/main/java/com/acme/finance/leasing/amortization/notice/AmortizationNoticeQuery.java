package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects amortization notices. Empty fields match all. */
public record AmortizationNoticeQuery(String segment, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(AmortizationNotice item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AmortizationNotice> apply(List<AmortizationNotice> items) {
        List<AmortizationNotice> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
