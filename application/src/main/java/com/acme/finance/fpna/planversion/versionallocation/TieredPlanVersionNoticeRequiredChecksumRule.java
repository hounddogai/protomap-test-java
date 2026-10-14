package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionNoticeRequiredChecksumRule(String message) implements TieredPlanVersionNoticeRule {
    @Override
    public List<String> check(TieredPlanVersionNotice item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
