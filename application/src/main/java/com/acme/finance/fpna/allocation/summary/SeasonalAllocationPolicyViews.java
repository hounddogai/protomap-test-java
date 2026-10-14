package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalAllocationPolicyViews {
    private SeasonalAllocationPolicyViews() {}

    public static SeasonalAllocationPolicyView toSeasonalAllocationPolicyView(SeasonalAllocationPolicy item) {
        return new SeasonalAllocationPolicyView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalAllocationPolicyView> toSeasonalAllocationPolicyViews(List<SeasonalAllocationPolicy> items) {
        List<SeasonalAllocationPolicyView> views = new ArrayList<>();
        for (SeasonalAllocationPolicy item : items) {
            views.add(toSeasonalAllocationPolicyView(item));
        }
        return views;
    }

    public static double sumSeasonalAllocationPolicyView(SeasonalAllocationPolicyView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedStartsAt + parsedMargin + (double) parsedSequence;
    }
}
