package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingTargetViews {
    private WithholdingTargetViews() {}

    public static WithholdingTargetView toWithholdingTargetView(WithholdingTarget item) {
        return new WithholdingTargetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getStartsAt()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingTargetView> toWithholdingTargetViews(List<WithholdingTarget> items) {
        List<WithholdingTargetView> views = new ArrayList<>();
        for (WithholdingTarget item : items) {
            views.add(toWithholdingTargetView(item));
        }
        return views;
    }

    public static double sumWithholdingTargetView(WithholdingTargetView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedStartsAt + parsedExposure + (double) parsedWindowDays;
    }
}
