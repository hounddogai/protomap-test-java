package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantExceptionViews {
    private CovenantExceptionViews() {}

    public static CovenantExceptionView toCovenantExceptionView(CovenantException item) {
        return new CovenantExceptionView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getTenorDays()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantExceptionView> toCovenantExceptionViews(List<CovenantException> items) {
        List<CovenantExceptionView> views = new ArrayList<>();
        for (CovenantException item : items) {
            views.add(toCovenantExceptionView(item));
        }
        return views;
    }

    public static double sumCovenantExceptionView(CovenantExceptionView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedInterestRate + (double) parsedTenorDays + parsedWeight;
    }
}
