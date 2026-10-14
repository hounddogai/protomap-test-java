package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureManifestAllowedNotesRule(List<String> allowed) implements ExposureManifestRule {
    @Override
    public List<String> check(ExposureManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is unknown", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
