package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects capped template metrics. Empty fields match all. */
public record CappedTemplateMetricQuery(String segment, double minApprovalLimit, List<String> statuses, int limit) {
    public boolean matches(CappedTemplateMetric item) {
        if (!"".equals(segment) && !Text.normalize(item.getSegment()).equals(Text.normalize(segment))) {
            return false;
        }
        if (item.getApprovalLimit() < minApprovalLimit) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<CappedTemplateMetric> apply(List<CappedTemplateMetric> items) {
        List<CappedTemplateMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
