package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingFilingWindowViews {
    private RollingFilingWindowViews() {}

    public static RollingFilingWindowView toRollingFilingWindowView(RollingFilingWindow item) {
        return new RollingFilingWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                item.getSource(),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getCostCenter(), 40),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingFilingWindowView> toRollingFilingWindowViews(List<RollingFilingWindow> items) {
        List<RollingFilingWindowView> views = new ArrayList<>();
        for (RollingFilingWindow item : items) {
            views.add(toRollingFilingWindowView(item));
        }
        return views;
    }

    public static double sumRollingFilingWindowView(RollingFilingWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedWindowDays + (double) parsedSequence + (double) parsedEndsAt;
    }
}
