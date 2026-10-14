package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback covenant rules. Empty fields match all. */
public record FallbackCovenantRuleQuery(String region, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(FallbackCovenantRule item) {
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

    public List<FallbackCovenantRule> apply(List<FallbackCovenantRule> items) {
        List<FallbackCovenantRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
