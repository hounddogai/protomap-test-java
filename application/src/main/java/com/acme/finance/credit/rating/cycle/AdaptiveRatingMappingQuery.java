package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive rating mappings. Empty fields match all. */
public record AdaptiveRatingMappingQuery(String locale, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(AdaptiveRatingMapping item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveRatingMapping> apply(List<AdaptiveRatingMapping> items) {
        List<AdaptiveRatingMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
