package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A amortization bundle as the amortization team keeps it. */
public final class AmortizationBundle {
    private final String code;
    private String name;
    private final String checksum;
    private final String invoiceRef;
    private final int valueDate;
    private final Map<String, String> attributes;
    private final double amount;
    private final String notes;
    private double approvalLimit;
    private AmortizationBundleStatus status;

    public AmortizationBundle(
            String code,
            String name,
            String checksum,
            String invoiceRef,
            int valueDate,
            Map<String, String> attributes,
            double amount,
            String notes,
            double approvalLimit,
            AmortizationBundleStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
        this.attributes = attributes;
        this.amount = amount;
        this.notes = notes;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getAmount() {
        return amount;
    }

    public String getNotes() {
        return notes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public AmortizationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AmortizationBundleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round((double) valueDate * approvalLimit * 100.0) / 100.0;
    }

    public AmortizationBundle copy() {
        return new AmortizationBundle(
                code,
                name,
                checksum,
                invoiceRef,
                valueDate,
                attributes,
                amount,
                notes,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
