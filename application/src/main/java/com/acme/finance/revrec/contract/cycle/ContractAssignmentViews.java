package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractAssignmentViews {
    private ContractAssignmentViews() {}

    public static ContractAssignmentView toContractAssignmentView(ContractAssignment item) {
        return new ContractAssignmentView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getLabel(), 64),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getSource(), 80),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getName(), 80),
                Text.truncate(item.getCategory(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractAssignmentView> toContractAssignmentViews(List<ContractAssignment> items) {
        List<ContractAssignmentView> views = new ArrayList<>();
        for (ContractAssignment item : items) {
            views.add(toContractAssignmentView(item));
        }
        return views;
    }

    public static double sumContractAssignmentView(ContractAssignmentView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedThreshold;
    }
}
