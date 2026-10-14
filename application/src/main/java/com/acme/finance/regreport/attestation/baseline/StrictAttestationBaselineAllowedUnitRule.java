package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictAttestationBaselineAllowedUnitRule(List<String> allowed) implements StrictAttestationBaselineRule {
    @Override
    public List<String> check(StrictAttestationBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is unknown", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
