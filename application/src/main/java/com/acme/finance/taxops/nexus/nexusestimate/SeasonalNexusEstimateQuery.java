package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal nexus estimates. Empty fields match all. */
public record SeasonalNexusEstimateQuery(String locale, int minAttempts, List<String> statuses, int limit) {
    public boolean matches(SeasonalNexusEstimate item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getAttempts() < minAttempts) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalNexusEstimate> apply(List<SeasonalNexusEstimate> items) {
        List<SeasonalNexusEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
