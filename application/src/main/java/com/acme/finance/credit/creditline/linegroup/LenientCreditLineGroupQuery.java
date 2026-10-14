package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient credit line groups. Empty fields match all. */
public record LenientCreditLineGroupQuery(String region, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(LenientCreditLineGroup item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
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

    public List<LenientCreditLineGroup> apply(List<LenientCreditLineGroup> items) {
        List<LenientCreditLineGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
