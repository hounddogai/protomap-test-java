package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionNoticeRequiredTitleRule(String message) implements TieredPlanVersionNoticeRule {
    @Override
    public List<String> check(TieredPlanVersionNotice item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
