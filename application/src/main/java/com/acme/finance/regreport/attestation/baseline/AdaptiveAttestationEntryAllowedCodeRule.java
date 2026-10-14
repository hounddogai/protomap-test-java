package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveAttestationEntryAllowedCodeRule(List<String> allowed) implements AdaptiveAttestationEntryRule {
    @Override
    public List<String> check(AdaptiveAttestationEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
