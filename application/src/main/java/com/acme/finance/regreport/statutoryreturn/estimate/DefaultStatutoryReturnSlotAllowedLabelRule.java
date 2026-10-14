package com.acme.finance.regreport.statutoryreturn.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultStatutoryReturnSlotAllowedLabelRule(
        List<String> allowed) implements DefaultStatutoryReturnSlotRule {
    @Override
    public List<String> check(DefaultStatutoryReturnSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
