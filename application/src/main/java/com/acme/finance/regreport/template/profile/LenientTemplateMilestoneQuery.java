package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects lenient template milestones. Empty fields match all. */
public record LenientTemplateMilestoneQuery(String title, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(LenientTemplateMilestone item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getCeiling() < minCeiling) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<LenientTemplateMilestone> apply(List<LenientTemplateMilestone> items) {
        List<LenientTemplateMilestone> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
