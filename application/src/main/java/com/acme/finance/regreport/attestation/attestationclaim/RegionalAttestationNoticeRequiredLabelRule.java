package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public record RegionalAttestationNoticeRequiredLabelRule(String message) implements RegionalAttestationNoticeRule {
    @Override
    public List<String> check(RegionalAttestationNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
