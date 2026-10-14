package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingDeferralCheckpointAllowedNameRule(List<String> allowed) implements PendingDeferralCheckpointRule {
    @Override
    public List<String> check(PendingDeferralCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
