package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundNoticeViews {
    private FundNoticeViews() {}

    public static FundNoticeView toFundNoticeView(FundNotice item) {
        return new FundNoticeView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getTimezone(), 80),
                Integer.toString(item.getAttempts()),
                item.getChecksum(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getCapacity()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundNoticeView> toFundNoticeViews(List<FundNotice> items) {
        List<FundNoticeView> views = new ArrayList<>();
        for (FundNotice item : items) {
            views.add(toFundNoticeView(item));
        }
        return views;
    }

    public static double sumFundNoticeView(FundNoticeView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedAttempts + (double) parsedCapacity;
    }
}
