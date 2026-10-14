package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationMappingAllowedSourceRule(List<String> allowed) implements AttestationMappingRule {
    @Override
    public List<String> check(AttestationMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is expired", item.getSource())));
        }
        return new ArrayList<>();
    }
}
