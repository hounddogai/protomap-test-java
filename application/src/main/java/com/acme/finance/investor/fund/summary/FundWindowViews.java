package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundWindowViews {
    private FundWindowViews() {}

    public static FundWindowView toFundWindowView(FundWindow item) {
        return new FundWindowView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isActive()),
                item.getInvoiceRef(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundWindowView> toFundWindowViews(List<FundWindow> items) {
        List<FundWindowView> views = new ArrayList<>();
        for (FundWindow item : items) {
            views.add(toFundWindowView(item));
        }
        return views;
    }

    public static double sumFundWindowView(FundWindowView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return (double) parsedTenorDays;
    }
}
