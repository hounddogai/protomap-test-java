package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCheckpointAllowedCodeRule(List<String> allowed) implements StatutoryReturnCheckpointRule {
    @Override
    public List<String> check(StatutoryReturnCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
