package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive right of use plans. Empty fields match all. */
public record AdaptiveRightOfUsePlanQuery(String title, double minRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveRightOfUsePlan item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getRate() < minRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveRightOfUsePlan> apply(List<AdaptiveRightOfUsePlan> items) {
        List<AdaptiveRightOfUsePlan> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
