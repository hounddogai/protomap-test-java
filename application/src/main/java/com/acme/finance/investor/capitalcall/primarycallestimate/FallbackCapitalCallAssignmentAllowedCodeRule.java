package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackCapitalCallAssignmentAllowedCodeRule(
        List<String> allowed) implements FallbackCapitalCallAssignmentRule {
    @Override
    public List<String> check(FallbackCapitalCallAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
