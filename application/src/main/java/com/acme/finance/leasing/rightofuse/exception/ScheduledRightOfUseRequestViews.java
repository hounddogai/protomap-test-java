package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRightOfUseRequestViews {
    private ScheduledRightOfUseRequestViews() {}

    public static ScheduledRightOfUseRequestView toScheduledRightOfUseRequestView(ScheduledRightOfUseRequest item) {
        return new ScheduledRightOfUseRequestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getGlAccount(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledRightOfUseRequestView> toScheduledRightOfUseRequestViews(List<ScheduledRightOfUseRequest> items) {
        List<ScheduledRightOfUseRequestView> views = new ArrayList<>();
        for (ScheduledRightOfUseRequest item : items) {
            views.add(toScheduledRightOfUseRequestView(item));
        }
        return views;
    }

    public static double sumScheduledRightOfUseRequestView(ScheduledRightOfUseRequestView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedExposure;
    }
}
