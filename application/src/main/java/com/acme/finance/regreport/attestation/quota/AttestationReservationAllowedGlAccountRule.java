package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AttestationReservationAllowedGlAccountRule(List<String> allowed) implements AttestationReservationRule {
    @Override
    public List<String> check(AttestationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is duplicated", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
