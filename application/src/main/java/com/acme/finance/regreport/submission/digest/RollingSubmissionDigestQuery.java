package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects rolling submission digests. Empty fields match all. */
public record RollingSubmissionDigestQuery(String name, double minScore, List<String> statuses, int limit) {
    public boolean matches(RollingSubmissionDigest item) {
        if (!"".equals(name) && !Text.normalize(item.getName()).equals(Text.normalize(name))) {
            return false;
        }
        if (item.getScore() < minScore) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<RollingSubmissionDigest> apply(List<RollingSubmissionDigest> items) {
        List<RollingSubmissionDigest> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
