package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryRightOfUseManifestViews {
    private PrimaryRightOfUseManifestViews() {}

    public static PrimaryRightOfUseManifestView toPrimaryRightOfUseManifestView(PrimaryRightOfUseManifest item) {
        return new PrimaryRightOfUseManifestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getWindowDays()),
                item.getOwnerId(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryRightOfUseManifestView> toPrimaryRightOfUseManifestViews(List<PrimaryRightOfUseManifest> items) {
        List<PrimaryRightOfUseManifestView> views = new ArrayList<>();
        for (PrimaryRightOfUseManifest item : items) {
            views.add(toPrimaryRightOfUseManifestView(item));
        }
        return views;
    }

    public static double sumPrimaryRightOfUseManifestView(PrimaryRightOfUseManifestView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedVersion + (double) parsedDurationMinutes + (double) parsedWindowDays;
    }
}
