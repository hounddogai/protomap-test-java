package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundScoreViews {
    private FundScoreViews() {}

    public static FundScoreView toFundScoreView(FundScore item) {
        return new FundScoreView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getGlAccount(), 120),
                Integer.toString(item.getTenorDays()),
                item.getCountry(),
                Text.truncate(item.getUnit(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundScoreView> toFundScoreViews(List<FundScore> items) {
        List<FundScoreView> views = new ArrayList<>();
        for (FundScore item : items) {
            views.add(toFundScoreView(item));
        }
        return views;
    }

    public static double sumFundScoreView(FundScoreView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
