package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record WithholdingDraftRequiredChecksumRule(String message) implements WithholdingDraftRule {
    @Override
    public List<String> check(WithholdingDraft item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
