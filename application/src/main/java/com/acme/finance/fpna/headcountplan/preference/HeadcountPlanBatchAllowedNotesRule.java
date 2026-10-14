package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBatchAllowedNotesRule(List<String> allowed) implements HeadcountPlanBatchRule {
    @Override
    public List<String> check(HeadcountPlanBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is expired", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
