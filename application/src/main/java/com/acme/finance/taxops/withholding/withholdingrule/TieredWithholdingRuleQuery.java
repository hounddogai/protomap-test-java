package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects tiered withholding rules. Empty fields match all. */
public record TieredWithholdingRuleQuery(String locale, int minRetries, List<String> statuses, int limit) {
    public boolean matches(TieredWithholdingRule item) {
        if (!"".equals(locale) && !Text.normalize(item.getLocale()).equals(Text.normalize(locale))) {
            return false;
        }
        if (item.getRetries() < minRetries) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<TieredWithholdingRule> apply(List<TieredWithholdingRule> items) {
        List<TieredWithholdingRule> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
