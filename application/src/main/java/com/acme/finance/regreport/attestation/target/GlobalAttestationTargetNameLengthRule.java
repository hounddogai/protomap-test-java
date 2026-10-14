package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalAttestationTargetNameLengthRule(int maxLength) implements GlobalAttestationTargetRule {
    @Override
    public List<String> check(GlobalAttestationTarget item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
