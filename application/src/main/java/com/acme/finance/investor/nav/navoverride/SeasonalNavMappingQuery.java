package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal nav mappings. Empty fields match all. */
public record SeasonalNavMappingQuery(String title, int minStartsAt, List<String> statuses, int limit) {
    public boolean matches(SeasonalNavMapping item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getStartsAt() < minStartsAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalNavMapping> apply(List<SeasonalNavMapping> items) {
        List<SeasonalNavMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
