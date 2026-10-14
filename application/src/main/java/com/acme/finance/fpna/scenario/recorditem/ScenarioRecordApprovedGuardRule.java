package com.acme.finance.fpna.scenario.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRecordApprovedGuardRule(double limit) implements ScenarioRecordRule {
    @Override
    public List<String> check(ScenarioRecord item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
