package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundScheduleAllowedCostCenterRule(List<String> allowed) implements FundScheduleRule {
    @Override
    public List<String> check(FundSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is missing", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
