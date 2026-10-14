package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSnapshotAllowedFiscalPeriodRule(List<String> allowed) implements HeadcountPlanSnapshotRule {
    @Override
    public List<String> check(HeadcountPlanSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is duplicated", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
