package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingRuleViews {
    private WithholdingRuleViews() {}

    public static WithholdingRuleView toWithholdingRuleView(WithholdingRule item) {
        return new WithholdingRuleView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getUnit(), 120),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isPinned()),
                item.getFiscalPeriod(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingRuleView> toWithholdingRuleViews(List<WithholdingRule> items) {
        List<WithholdingRuleView> views = new ArrayList<>();
        for (WithholdingRule item : items) {
            views.add(toWithholdingRuleView(item));
        }
        return views;
    }

    public static double sumWithholdingRuleView(WithholdingRuleView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedBookingDate + parsedInterestRate + parsedWeight;
    }
}
