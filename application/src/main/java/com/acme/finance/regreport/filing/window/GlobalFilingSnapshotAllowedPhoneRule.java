package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalFilingSnapshotAllowedPhoneRule(List<String> allowed) implements GlobalFilingSnapshotRule {
    @Override
    public List<String> check(GlobalFilingSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is missing", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
