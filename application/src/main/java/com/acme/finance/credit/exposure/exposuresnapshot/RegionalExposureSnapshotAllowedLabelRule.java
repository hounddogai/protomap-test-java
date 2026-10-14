package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalExposureSnapshotAllowedLabelRule(List<String> allowed) implements RegionalExposureSnapshotRule {
    @Override
    public List<String> check(RegionalExposureSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
