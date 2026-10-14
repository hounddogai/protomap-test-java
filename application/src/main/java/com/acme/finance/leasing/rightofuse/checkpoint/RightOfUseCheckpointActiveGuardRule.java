package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseCheckpointActiveGuardRule(double limit) implements RightOfUseCheckpointRule {
    @Override
    public List<String> check(RightOfUseCheckpoint item) {
        if (item.isActive() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while active", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
