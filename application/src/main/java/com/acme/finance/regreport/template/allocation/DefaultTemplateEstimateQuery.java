package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects default template estimates. Empty fields match all. */
public record DefaultTemplateEstimateQuery(String name, int minCapacity, List<String> statuses, int limit) {
    public boolean matches(DefaultTemplateEstimate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getCapacity() < minCapacity) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<DefaultTemplateEstimate> apply(List<DefaultTemplateEstimate> items) {
        List<DefaultTemplateEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
