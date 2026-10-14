package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRightOfUseScheduleViews {
    private AdaptiveRightOfUseScheduleViews() {}

    public static AdaptiveRightOfUseScheduleView toAdaptiveRightOfUseScheduleView(AdaptiveRightOfUseSchedule item) {
        return new AdaptiveRightOfUseScheduleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getAttempts()),
                item.getNotes(),
                String.valueOf(item.isApproved()),
                item.getCounterparty(),
                Text.truncate(item.getFiscalPeriod(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getInvoiceRef(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRightOfUseScheduleView> toAdaptiveRightOfUseScheduleViews(List<AdaptiveRightOfUseSchedule> items) {
        List<AdaptiveRightOfUseScheduleView> views = new ArrayList<>();
        for (AdaptiveRightOfUseSchedule item : items) {
            views.add(toAdaptiveRightOfUseScheduleView(item));
        }
        return views;
    }

    public static double sumAdaptiveRightOfUseScheduleView(AdaptiveRightOfUseScheduleView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        return parsedWeight + (double) parsedAttempts + parsedThreshold;
    }
}
