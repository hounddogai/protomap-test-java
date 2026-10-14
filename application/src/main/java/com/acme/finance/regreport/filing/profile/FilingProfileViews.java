package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingProfileViews {
    private FilingProfileViews() {}

    public static FilingProfileView toFilingProfileView(FilingProfile item) {
        return new FilingProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getUnit(), 40),
                Text.truncate(item.getCounterparty(), 40),
                item.getChannel(),
                Integer.toString(item.getDurationMinutes()),
                item.getTimezone(),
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
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
