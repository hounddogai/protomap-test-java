package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationNoticeRequiredCounterpartyRule(String message) implements CappedAttestationNoticeRule {
    @Override
    public List<String> check(CappedAttestationNotice item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
