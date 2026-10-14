package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingDraftAllowedGlAccountRule(List<String> allowed) implements WithholdingDraftRule {
    @Override
    public List<String> check(WithholdingDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is missing", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
