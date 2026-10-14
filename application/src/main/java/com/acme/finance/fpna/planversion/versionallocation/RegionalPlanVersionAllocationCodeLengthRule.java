package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;

public record RegionalPlanVersionAllocationCodeLengthRule(int maxLength) implements RegionalPlanVersionAllocationRule {
    @Override
    public List<String> check(RegionalPlanVersionAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
