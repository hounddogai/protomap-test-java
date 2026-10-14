package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global commitment mappings. Empty fields match all. */
public record GlobalCommitmentMappingQuery(String region, double minFxRate, List<String> statuses, int limit) {
    public boolean matches(GlobalCommitmentMapping item) {
        if (!"".equals(region) && !Text.normalize(item.getRegion()).equals(Text.normalize(region))) {
            return false;
        }
        if (item.getFxRate() < minFxRate) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<GlobalCommitmentMapping> apply(List<GlobalCommitmentMapping> items) {
        List<GlobalCommitmentMapping> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
