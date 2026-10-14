package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundGroupViews {
    private FundGroupViews() {}

    public static FundGroupView toFundGroupView(FundGroup item) {
        return new FundGroupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getPhone(), 120),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundGroupView> toFundGroupViews(List<FundGroup> items) {
        List<FundGroupView> views = new ArrayList<>();
        for (FundGroup item : items) {
            views.add(toFundGroupView(item));
        }
        return views;
    }

    public static double sumFundGroupView(FundGroupView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedScore + (double) parsedLimit + (double) parsedVersion;
    }
}
