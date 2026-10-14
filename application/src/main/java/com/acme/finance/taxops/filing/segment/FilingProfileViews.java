package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingProfileViews {
    private FilingProfileViews() {}

    public static FilingProfileView toFilingProfileView(FilingProfile item) {
        return new FilingProfileView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingProfileView> toFilingProfileViews(List<FilingProfile> items) {
        List<FilingProfileView> views = new ArrayList<>();
        for (FilingProfile item : items) {
            views.add(toFilingProfileView(item));
        }
        return views;
    }

    public static double sumFilingProfileView(FilingProfileView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        return (double) parsedRevision + (double) parsedExpiresAt + (double) parsedUpdatedAt;
    }
}
