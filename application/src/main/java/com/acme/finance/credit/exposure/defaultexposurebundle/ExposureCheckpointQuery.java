package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects exposure checkpoints. Empty fields match all. */
public record ExposureCheckpointQuery(String region, int minCreatedAt, List<String> statuses, int limit) {
    public boolean matches(ExposureCheckpoint item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getCreatedAt() < minCreatedAt) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ExposureCheckpoint> apply(List<ExposureCheckpoint> items) {
        List<ExposureCheckpoint> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
