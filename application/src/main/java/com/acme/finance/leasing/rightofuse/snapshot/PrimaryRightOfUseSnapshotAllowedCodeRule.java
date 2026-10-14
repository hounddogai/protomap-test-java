package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseSnapshotAllowedCodeRule(List<String> allowed) implements PrimaryRightOfUseSnapshotRule {
    @Override
    public List<String> check(PrimaryRightOfUseSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
