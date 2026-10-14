package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling headcount plan templates. Empty fields match all. */
public record RollingHeadcountPlanTemplateQuery(String title, int minQuantity, List<String> statuses, int limit) {
    public boolean matches(RollingHeadcountPlanTemplate item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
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

    public List<RollingHeadcountPlanTemplate> apply(List<RollingHeadcountPlanTemplate> items) {
        List<RollingHeadcountPlanTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
