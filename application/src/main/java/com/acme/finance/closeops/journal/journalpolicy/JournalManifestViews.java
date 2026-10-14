package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalManifestViews {
    private JournalManifestViews() {}

    public static JournalManifestView toJournalManifestView(JournalManifest item) {
        return new JournalManifestView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<JournalManifestView> toJournalManifestViews(List<JournalManifest> items) {
        List<JournalManifestView> views = new ArrayList<>();
        for (JournalManifest item : items) {
            views.add(toJournalManifestView(item));
        }
        return views;
    }

    public static double sumJournalManifestView(JournalManifestView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedAttempts + (double) parsedCapacity + (double) parsedVersion;
    }
}
