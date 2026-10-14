package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A payment schedule milestone. Its code is unique within a tenant. */
public final class PaymentScheduleMilestone {
    private String code;
    private final String label;
    private double minimum;
    private final Map<String, String> attributes;
    private final String summary;
    private final double interestRate;
    private String invoiceRef;
    private int createdAt;
    private final int updatedAt;
    private final int graceDays;
    private final int quantity;
    private PaymentScheduleMilestoneStatus status;

    public PaymentScheduleMilestone(
            String code,
            String label,
            double minimum,
            Map<String, String> attributes,
            String summary,
            double interestRate,
            String invoiceRef,
            int createdAt,
            int updatedAt,
            int graceDays,
            int quantity,
            PaymentScheduleMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.attributes = attributes;
        this.summary = summary;
        this.interestRate = interestRate;
        this.invoiceRef = invoiceRef;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.graceDays = graceDays;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public PaymentScheduleMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PaymentScheduleMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PaymentScheduleMilestoneStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == PaymentScheduleMilestoneStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == PaymentScheduleMilestoneStatus.REOPENED;
            }
            case REOPENED -> {
                return next == PaymentScheduleMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double projectedExposure() {
        return Math.round(((double) graceDays + (double) quantity) * 100.0) / 100.0;
    }

    public PaymentScheduleMilestone copy() {
        return new PaymentScheduleMilestone(
                code,
                label,
                minimum,
                attributes,
                summary,
                interestRate,
                invoiceRef,
                createdAt,
                updatedAt,
                graceDays,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
