package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDriverExceptionViews {
    private StrictDriverExceptionViews() {}

    public static StrictDriverExceptionView toStrictDriverExceptionView(StrictDriverException item) {
        return new StrictDriverExceptionView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDriverExceptionView> toStrictDriverExceptionViews(List<StrictDriverException> items) {
        List<StrictDriverExceptionView> views = new ArrayList<>();
        for (StrictDriverException item : items) {
            views.add(toStrictDriverExceptionView(item));
        }
        return views;
    }

    public static double sumStrictDriverExceptionView(StrictDriverExceptionView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedStartsAt + parsedApprovalLimit + parsedWeight;
    }
}
