package com.acme.finance.spendctl.policybreach.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachWindowViews {
    private PolicyBreachWindowViews() {}

    public static PolicyBreachWindowView toPolicyBreachWindowView(PolicyBreachWindow item) {
        return new PolicyBreachWindowView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCapacity()),
                item.getChecksum(),
                Text.truncate(item.getOwnerId(), 64),
                Text.truncate(item.getCountry(), 120),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PolicyBreachWindowView> toPolicyBreachWindowViews(List<PolicyBreachWindow> items) {
        List<PolicyBreachWindowView> views = new ArrayList<>();
        for (PolicyBreachWindow item : items) {
            views.add(toPolicyBreachWindowView(item));
        }
        return views;
    }

    public static double sumPolicyBreachWindowView(PolicyBreachWindowView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedApprovalLimit + (double) parsedCapacity + (double) parsedSequence;
    }
}
