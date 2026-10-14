package com.acme.finance.taxops.taxlot.lotplan;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxLotPlanCostRangeRule(double min, double max) implements StrictTaxLotPlanRule {
    @Override
    public List<String> check(StrictTaxLotPlan item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
