package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverBundleViews {
    private DriverBundleViews() {}

    public static DriverBundleView toDriverBundleView(DriverBundle item) {
        return new DriverBundleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getEntityCode(), 40),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DriverBundleView> toDriverBundleViews(List<DriverBundle> items) {
        List<DriverBundleView> views = new ArrayList<>();
        for (DriverBundle item : items) {
            views.add(toDriverBundleView(item));
        }
        return views;
    }

    public static double sumDriverBundleView(DriverBundleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedApprovalLimit + (double) parsedRetries + (double) parsedGraceDays;
    }
}
