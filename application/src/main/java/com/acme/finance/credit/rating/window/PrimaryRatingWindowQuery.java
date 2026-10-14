package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects primary rating windows. Empty fields match all. */
public record PrimaryRatingWindowQuery(String locale, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(PrimaryRatingWindow item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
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

    public List<PrimaryRatingWindow> apply(List<PrimaryRatingWindow> items) {
        List<PrimaryRatingWindow> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
