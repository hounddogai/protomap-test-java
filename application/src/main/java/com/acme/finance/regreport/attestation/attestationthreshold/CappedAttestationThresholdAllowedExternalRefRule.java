package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedAttestationThresholdAllowedExternalRefRule(
        List<String> allowed) implements CappedAttestationThresholdRule {
    @Override
    public List<String> check(CappedAttestationThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is out of range", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
