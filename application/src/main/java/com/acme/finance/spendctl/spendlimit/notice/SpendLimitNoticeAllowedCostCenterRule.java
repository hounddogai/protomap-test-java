package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitNoticeAllowedCostCenterRule(List<String> allowed) implements SpendLimitNoticeRule {
    @Override
    public List<String> check(SpendLimitNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is stale", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
