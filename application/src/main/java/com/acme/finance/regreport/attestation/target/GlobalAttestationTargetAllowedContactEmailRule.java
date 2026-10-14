package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalAttestationTargetAllowedContactEmailRule(
        List<String> allowed) implements GlobalAttestationTargetRule {
    @Override
    public List<String> check(GlobalAttestationTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is duplicated", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
