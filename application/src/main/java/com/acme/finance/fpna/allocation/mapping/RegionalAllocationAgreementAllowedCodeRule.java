package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationAgreementAllowedCodeRule(
        List<String> allowed) implements RegionalAllocationAgreementRule {
    @Override
    public List<String> check(RegionalAllocationAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
