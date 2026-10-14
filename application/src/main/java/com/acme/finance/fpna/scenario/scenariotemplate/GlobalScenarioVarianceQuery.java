package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects global scenario variances. Empty fields match all. */
public record GlobalScenarioVarianceQuery(String unit, double minInterestRate, List<String> statuses, int limit) {
    public boolean matches(GlobalScenarioVariance item) {
        if (!"".equals(unit) && !Text.normalize(item.getUnit()).equals(Text.normalize(unit))) {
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

    public List<GlobalScenarioVariance> apply(List<GlobalScenarioVariance> items) {
        List<GlobalScenarioVariance> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
