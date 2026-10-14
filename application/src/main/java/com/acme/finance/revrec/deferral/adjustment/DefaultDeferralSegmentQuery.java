package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default deferral segments. Empty fields match all. */
public record DefaultDeferralSegmentQuery(String segment, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(DefaultDeferralSegment item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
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

    public List<DefaultDeferralSegment> apply(List<DefaultDeferralSegment> items) {
        List<DefaultDeferralSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
