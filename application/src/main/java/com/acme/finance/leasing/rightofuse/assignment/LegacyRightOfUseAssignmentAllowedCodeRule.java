package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAssignmentAllowedCodeRule(
        List<String> allowed) implements LegacyRightOfUseAssignmentRule {
    @Override
    public List<String> check(LegacyRightOfUseAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
