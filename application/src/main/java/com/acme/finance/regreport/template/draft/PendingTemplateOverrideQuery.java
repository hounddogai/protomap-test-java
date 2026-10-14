package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects pending template overrides. Empty fields match all. */
public record PendingTemplateOverrideQuery(String title, double minCeiling, List<String> statuses, int limit) {
    public boolean matches(PendingTemplateOverride item) {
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

    public List<PendingTemplateOverride> apply(List<PendingTemplateOverride> items) {
        List<PendingTemplateOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
