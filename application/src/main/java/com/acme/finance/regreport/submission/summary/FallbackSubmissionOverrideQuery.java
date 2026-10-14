package com.acme.finance.regreport.submission.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects fallback submission overrides. Empty fields match all. */
public record FallbackSubmissionOverrideQuery(String channel, double minMargin, List<String> statuses, int limit) {
    public boolean matches(FallbackSubmissionOverride item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getMargin() < minMargin) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<FallbackSubmissionOverride> apply(List<FallbackSubmissionOverride> items) {
        List<FallbackSubmissionOverride> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
