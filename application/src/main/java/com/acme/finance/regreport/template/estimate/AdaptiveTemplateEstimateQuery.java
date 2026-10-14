package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive template estimates. Empty fields match all. */
public record AdaptiveTemplateEstimateQuery(String name, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveTemplateEstimate item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getInterestRate() < minInterestRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveTemplateEstimate> apply(List<AdaptiveTemplateEstimate> items) {
        List<AdaptiveTemplateEstimate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
