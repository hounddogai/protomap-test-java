package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseAuditAllowedLabelRule(List<String> allowed) implements ManualRightOfUseAuditRule {
    @Override
    public List<String> check(ManualRightOfUseAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
