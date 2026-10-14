package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionNoticeAllowedSummaryRule(List<String> allowed) implements TieredPlanVersionNoticeRule {
    @Override
    public List<String> check(TieredPlanVersionNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is above maximum", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
