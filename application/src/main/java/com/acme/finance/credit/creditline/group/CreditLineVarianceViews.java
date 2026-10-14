package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineVarianceViews {
    private CreditLineVarianceViews() {}

    public static CreditLineVarianceView toCreditLineVarianceView(CreditLineVariance item) {
        return new CreditLineVarianceView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getEntityCode(), 64),
                item.getUnit(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineVarianceView> toCreditLineVarianceViews(List<CreditLineVariance> items) {
        List<CreditLineVarianceView> views = new ArrayList<>();
        for (CreditLineVariance item : items) {
            views.add(toCreditLineVarianceView(item));
        }
        return views;
    }

    public static double sumCreditLineVarianceView(CreditLineVarianceView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedGraceDays + (double) parsedTenorDays + parsedInterestRate;
    }
}
