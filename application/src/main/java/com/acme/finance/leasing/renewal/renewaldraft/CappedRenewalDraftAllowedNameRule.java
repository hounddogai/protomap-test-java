package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedRenewalDraftAllowedNameRule(List<String> allowed) implements CappedRenewalDraftRule {
    @Override
    public List<String> check(CappedRenewalDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
