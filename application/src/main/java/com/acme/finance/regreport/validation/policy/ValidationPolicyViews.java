package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationPolicyViews {
    private ValidationPolicyViews() {}

    public static ValidationPolicyView toValidationPolicyView(ValidationPolicy item) {
        return new ValidationPolicyView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getLedgerCode(), 120),
                item.getFiscalPeriod(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getSequence()),
                item.getCountry(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationPolicyView> toValidationPolicyViews(List<ValidationPolicy> items) {
        List<ValidationPolicyView> views = new ArrayList<>();
        for (ValidationPolicy item : items) {
            views.add(toValidationPolicyView(item));
        }
        return views;
    }

    public static double sumValidationPolicyView(ValidationPolicyView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedEndsAt + parsedApprovalLimit + (double) parsedSequence;
    }
}
