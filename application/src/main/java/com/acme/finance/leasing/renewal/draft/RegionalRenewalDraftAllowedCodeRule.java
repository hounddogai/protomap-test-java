package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalRenewalDraftAllowedCodeRule(List<String> allowed) implements RegionalRenewalDraftRule {
    @Override
    public List<String> check(RegionalRenewalDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
