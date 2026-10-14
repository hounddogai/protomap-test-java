package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseExceptionViews {
    private RightOfUseExceptionViews() {}

    public static RightOfUseExceptionView toRightOfUseExceptionView(RightOfUseException item) {
        return new RightOfUseExceptionView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseExceptionView> toRightOfUseExceptionViews(List<RightOfUseException> items) {
        List<RightOfUseExceptionView> views = new ArrayList<>();
        for (RightOfUseException item : items) {
            views.add(toRightOfUseExceptionView(item));
        }
        return views;
    }

    public static double sumRightOfUseExceptionView(RightOfUseExceptionView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedRate + (double) parsedTenorDays + parsedThreshold;
    }
}
