package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationNoticeAllowedUnitRule(List<String> allowed) implements AllocationNoticeRule {
    @Override
    public List<String> check(AllocationNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is blocked", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
