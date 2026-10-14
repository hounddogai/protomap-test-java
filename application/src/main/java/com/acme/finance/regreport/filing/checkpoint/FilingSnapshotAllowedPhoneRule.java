package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotAllowedPhoneRule(List<String> allowed) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is inconsistent", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
