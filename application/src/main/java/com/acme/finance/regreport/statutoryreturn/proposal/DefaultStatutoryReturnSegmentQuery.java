package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default statutory return segments. Empty fields match all. */
public record DefaultStatutoryReturnSegmentQuery(String source, double minDiscount, List<String> statuses, int limit) {
    public boolean matches(DefaultStatutoryReturnSegment item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getDiscount() < minDiscount) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultStatutoryReturnSegment> apply(List<DefaultStatutoryReturnSegment> items) {
        List<DefaultStatutoryReturnSegment> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
