package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionPreferenceViews {
    private ProvisionPreferenceViews() {}

    public static ProvisionPreferenceView toProvisionPreferenceView(ProvisionPreference item) {
        return new ProvisionPreferenceView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getUpdatedAt()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionPreferenceView> toProvisionPreferenceViews(List<ProvisionPreference> items) {
        List<ProvisionPreferenceView> views = new ArrayList<>();
        for (ProvisionPreference item : items) {
            views.add(toProvisionPreferenceView(item));
        }
        return views;
    }

    public static double sumProvisionPreferenceView(ProvisionPreferenceView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedSequence + parsedScore + (double) parsedUpdatedAt;
    }
}
