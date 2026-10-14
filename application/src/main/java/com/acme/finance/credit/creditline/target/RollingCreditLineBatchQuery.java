package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling credit line batches. Empty fields match all. */
public record RollingCreditLineBatchQuery(String segment, double minPrincipal, List<String> statuses, int limit) {
    public boolean matches(RollingCreditLineBatch item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getPrincipal() < minPrincipal) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingCreditLineBatch> apply(List<RollingCreditLineBatch> items) {
        List<RollingCreditLineBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
