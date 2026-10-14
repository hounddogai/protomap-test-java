package com.acme.finance.regreport.attestation.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationWindowAllowedTitleRule(List<String> allowed) implements AttestationWindowRule {
    @Override
    public List<String> check(AttestationWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is expired", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
