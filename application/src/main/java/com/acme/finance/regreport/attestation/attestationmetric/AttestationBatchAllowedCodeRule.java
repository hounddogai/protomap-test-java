package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationBatchAllowedCodeRule(List<String> allowed) implements AttestationBatchRule {
    @Override
    public List<String> check(AttestationBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
