package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineMappingViews {
    private CreditLineMappingViews() {}

    public static CreditLineMappingView toCreditLineMappingView(CreditLineMapping item) {
        return new CreditLineMappingView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getEntityCode(), 80),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineMappingView> toCreditLineMappingViews(List<CreditLineMapping> items) {
        List<CreditLineMappingView> views = new ArrayList<>();
        for (CreditLineMapping item : items) {
            views.add(toCreditLineMappingView(item));
        }
        return views;
    }

    public static double sumCreditLineMappingView(CreditLineMappingView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedInterestRate + (double) parsedEndsAt + (double) parsedTenorDays;
    }
}
