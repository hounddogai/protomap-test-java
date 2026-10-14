package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects covenant templates. Empty fields match all. */
public record CovenantTemplateQuery(String category, int minGraceDays, List<String> statuses, int limit) {
    public boolean matches(CovenantTemplate item) {
        if (!"".equals(category) && !Text.normalize(item.getCategory()).equals(Text.normalize(category))) {
            return false;
        }
        if (item.getGraceDays() < minGraceDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CovenantTemplate> apply(List<CovenantTemplate> items) {
        List<CovenantTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
