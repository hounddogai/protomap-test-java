package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseExceptionViews {
    private PeriodCloseExceptionViews() {}

    public static PeriodCloseExceptionView toPeriodCloseExceptionView(PeriodCloseException item) {
        return new PeriodCloseExceptionView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getGraceDays()),
                item.getCategory(),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseExceptionView> toPeriodCloseExceptionViews(List<PeriodCloseException> items) {
        List<PeriodCloseExceptionView> views = new ArrayList<>();
        for (PeriodCloseException item : items) {
            views.add(toPeriodCloseExceptionView(item));
        }
        return views;
    }

    public static double sumPeriodCloseExceptionView(PeriodCloseExceptionView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedTenorDays + (double) parsedAttempts + (double) parsedWindowDays;
    }
}
