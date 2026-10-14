package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractSegmentAllowedCodeRule(List<String> allowed) implements AdaptiveContractSegmentRule {
    @Override
    public List<String> check(AdaptiveContractSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
