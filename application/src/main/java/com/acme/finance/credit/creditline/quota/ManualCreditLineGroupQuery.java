package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects manual credit line groups. Empty fields match all. */
public record ManualCreditLineGroupQuery(String region, double minRate, List<String> statuses, int limit) {
    public boolean matches(ManualCreditLineGroup item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<ManualCreditLineGroup> apply(List<ManualCreditLineGroup> items) {
        List<ManualCreditLineGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
