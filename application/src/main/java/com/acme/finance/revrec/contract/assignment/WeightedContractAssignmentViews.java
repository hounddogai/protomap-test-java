package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedContractAssignmentViews {
    private WeightedContractAssignmentViews() {}

    public static WeightedContractAssignmentView toWeightedContractAssignmentView(WeightedContractAssignment item) {
        return new WeightedContractAssignmentView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSource(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getSequence()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedContractAssignmentView> toWeightedContractAssignmentViews(List<WeightedContractAssignment> items) {
        List<WeightedContractAssignmentView> views = new ArrayList<>();
        for (WeightedContractAssignment item : items) {
            views.add(toWeightedContractAssignmentView(item));
        }
        return views;
    }

    public static double sumWeightedContractAssignmentView(WeightedContractAssignmentView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedWeight = Double.parseDouble(view.weightText());
        return parsedApprovalLimit + parsedTaxRate + parsedWeight;
    }
}
