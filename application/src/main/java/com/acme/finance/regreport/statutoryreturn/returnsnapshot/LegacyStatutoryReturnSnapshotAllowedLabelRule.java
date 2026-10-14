package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnSnapshotAllowedLabelRule(
        List<String> allowed) implements LegacyStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(LegacyStatutoryReturnSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
