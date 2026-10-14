package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepManifestViews {
    private SweepManifestViews() {}

    public static SweepManifestView toSweepManifestView(SweepManifest item) {
        return new SweepManifestView(
                item.getCode(),
                item.getTitle(),
                item.getChecksum(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getOwnerId(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepManifestView> toSweepManifestViews(List<SweepManifest> items) {
        List<SweepManifestView> views = new ArrayList<>();
        for (SweepManifest item : items) {
            views.add(toSweepManifestView(item));
        }
        return views;
    }

    public static double sumSweepManifestView(SweepManifestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
