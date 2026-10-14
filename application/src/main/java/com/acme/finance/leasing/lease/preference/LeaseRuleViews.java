package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseRuleViews {
    private LeaseRuleViews() {}

    public static LeaseRuleView toLeaseRuleView(LeaseRule item) {
        return new LeaseRuleView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCounterparty(),
                Text.truncate(item.getChecksum(), 40),
                item.getGlAccount(),
                item.getOwnerId(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseRuleView> toLeaseRuleViews(List<LeaseRule> items) {
        List<LeaseRuleView> views = new ArrayList<>();
        for (LeaseRule item : items) {
            views.add(toLeaseRuleView(item));
        }
        return views;
    }

    public static double sumLeaseRuleView(LeaseRuleView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedPrincipal + parsedRate + parsedInterestRate;
    }
}
