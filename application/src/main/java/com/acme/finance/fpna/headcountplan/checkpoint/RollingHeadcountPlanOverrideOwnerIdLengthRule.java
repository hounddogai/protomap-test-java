package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RollingHeadcountPlanOverrideOwnerIdLengthRule(int maxLength) implements RollingHeadcountPlanOverrideRule {
    @Override
    public List<String> check(RollingHeadcountPlanOverride item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
