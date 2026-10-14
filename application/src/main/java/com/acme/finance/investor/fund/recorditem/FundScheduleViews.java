package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundScheduleViews {
    private FundScheduleViews() {}

    public static FundScheduleView toFundScheduleView(FundSchedule item) {
        return new FundScheduleView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getCostCenter(), 80),
                item.getNotes(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundScheduleView> toFundScheduleViews(List<FundSchedule> items) {
        List<FundScheduleView> views = new ArrayList<>();
        for (FundSchedule item : items) {
            views.add(toFundScheduleView(item));
        }
        return views;
    }

    public static double sumFundScheduleView(FundScheduleView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedSequence;
    }
}
