package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationItemAllowedCodeRule(List<String> allowed) implements FallbackAllocationItemRule {
    @Override
    public List<String> check(FallbackAllocationItem item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
