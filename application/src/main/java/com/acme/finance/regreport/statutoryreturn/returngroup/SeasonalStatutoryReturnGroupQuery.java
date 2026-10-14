package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal statutory return groups. Empty fields match all. */
public record SeasonalStatutoryReturnGroupQuery(String locale, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(SeasonalStatutoryReturnGroup item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalStatutoryReturnGroup> apply(List<SeasonalStatutoryReturnGroup> items) {
        List<SeasonalStatutoryReturnGroup> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
