package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects adaptive headcount plan batches. Empty fields match all. */
public record AdaptiveHeadcountPlanBatchQuery(String source, int minValueDate, List<String> statuses, int limit) {
    public boolean matches(AdaptiveHeadcountPlanBatch item) {
        if (!"".equals(source) && !Text.normalize(item.getSource()).equals(Text.normalize(source))) {
            return false;
        }
        if (item.getValueDate() < minValueDate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<AdaptiveHeadcountPlanBatch> apply(List<AdaptiveHeadcountPlanBatch> items) {
        List<AdaptiveHeadcountPlanBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
