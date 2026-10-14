package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects contract metrics. Empty fields match all. */
public record ContractMetricQuery(String channel, double minThreshold, List<String> statuses, int limit) {
    public boolean matches(ContractMetric item) {
        if (!"".equals(channel) && !Text.normalize(item.getChannel()).equals(Text.normalize(channel))) {
            return false;
        }
        if (item.getThreshold() < minThreshold) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<ContractMetric> apply(List<ContractMetric> items) {
        List<ContractMetric> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
