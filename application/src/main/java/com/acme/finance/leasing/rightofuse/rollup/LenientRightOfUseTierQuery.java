package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient right of use tiers. Empty fields match all. */
public record LenientRightOfUseTierQuery(String locale, int minUpdatedAt, List<String> statuses, int limit) {
    public boolean matches(LenientRightOfUseTier item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getUpdatedAt() < minUpdatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientRightOfUseTier> apply(List<LenientRightOfUseTier> items) {
        List<LenientRightOfUseTier> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
