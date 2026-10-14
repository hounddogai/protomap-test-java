package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnSnapshotAllowedNotesRule(
        List<String> allowed) implements TieredStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(TieredStatutoryReturnSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is blocked", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
