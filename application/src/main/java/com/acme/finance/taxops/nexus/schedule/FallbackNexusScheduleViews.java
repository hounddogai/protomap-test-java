package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackNexusScheduleViews {
    private FallbackNexusScheduleViews() {}

    public static FallbackNexusScheduleView toFallbackNexusScheduleView(FallbackNexusSchedule item) {
        return new FallbackNexusScheduleView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getPriority()),
                item.getInvoiceRef(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getUnit(),
                Text.truncate(item.getDescription(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackNexusScheduleView> toFallbackNexusScheduleViews(List<FallbackNexusSchedule> items) {
        List<FallbackNexusScheduleView> views = new ArrayList<>();
        for (FallbackNexusSchedule item : items) {
            views.add(toFallbackNexusScheduleView(item));
        }
        return views;
    }

    public static double sumFallbackNexusScheduleView(FallbackNexusScheduleView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedPriority + (double) parsedVersion + parsedInterestRate;
    }
}
