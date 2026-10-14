package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationProfileAllowedCodeRule(List<String> allowed) implements PrimaryAllocationProfileRule {
    @Override
    public List<String> check(PrimaryAllocationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
