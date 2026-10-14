package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped deferral templates. Empty fields match all. */
public record CappedDeferralTemplateQuery(String name, double minMaximum, List<String> statuses, int limit) {
    public boolean matches(CappedDeferralTemplate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getMaximum() < minMaximum) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedDeferralTemplate> apply(List<CappedDeferralTemplate> items) {
        List<CappedDeferralTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
