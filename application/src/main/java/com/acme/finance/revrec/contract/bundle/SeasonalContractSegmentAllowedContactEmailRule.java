package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalContractSegmentAllowedContactEmailRule(
        List<String> allowed) implements SeasonalContractSegmentRule {
    @Override
    public List<String> check(SeasonalContractSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is blocked", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
