package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingAttestationOverrideAllowedTimezoneRule(
        List<String> allowed) implements RollingAttestationOverrideRule {
    @Override
    public List<String> check(RollingAttestationOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is above maximum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
