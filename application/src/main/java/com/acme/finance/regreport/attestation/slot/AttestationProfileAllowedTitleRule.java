package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationProfileAllowedTitleRule(List<String> allowed) implements AttestationProfileRule {
    @Override
    public List<String> check(AttestationProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is expired", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
