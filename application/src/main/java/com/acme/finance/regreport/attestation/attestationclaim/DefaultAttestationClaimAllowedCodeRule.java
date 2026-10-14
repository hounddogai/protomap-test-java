package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultAttestationClaimAllowedCodeRule(List<String> allowed) implements DefaultAttestationClaimRule {
    @Override
    public List<String> check(DefaultAttestationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
