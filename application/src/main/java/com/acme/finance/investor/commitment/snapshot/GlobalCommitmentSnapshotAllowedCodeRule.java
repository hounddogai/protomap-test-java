package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentSnapshotAllowedCodeRule(List<String> allowed) implements GlobalCommitmentSnapshotRule {
    @Override
    public List<String> check(GlobalCommitmentSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
