package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback submission batches. Empty fields match all. */
public record FallbackSubmissionBatchQuery(String channel, int minPriority, List<String> statuses, int limit) {
    public boolean matches(FallbackSubmissionBatch item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getPriority() < minPriority) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackSubmissionBatch> apply(List<FallbackSubmissionBatch> items) {
        List<FallbackSubmissionBatch> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
