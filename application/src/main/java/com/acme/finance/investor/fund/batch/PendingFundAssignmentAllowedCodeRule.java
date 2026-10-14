package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingFundAssignmentAllowedCodeRule(List<String> allowed) implements PendingFundAssignmentRule {
    @Override
    public List<String> check(PendingFundAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
