package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineAssignmentAllowedCodeRule(List<String> allowed) implements CreditLineAssignmentRule {
    @Override
    public List<String> check(CreditLineAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
