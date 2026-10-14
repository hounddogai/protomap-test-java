package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundThresholdViews {
    private FundThresholdViews() {}

    public static FundThresholdView toFundThresholdView(FundThreshold item) {
        return new FundThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getChecksum(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundThresholdView> toFundThresholdViews(List<FundThreshold> items) {
        List<FundThresholdView> views = new ArrayList<>();
        for (FundThreshold item : items) {
            views.add(toFundThresholdView(item));
        }
        return views;
    }

    public static double sumFundThresholdView(FundThresholdView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedValueDate + (double) parsedTenorDays + (double) parsedLimit;
    }
}
