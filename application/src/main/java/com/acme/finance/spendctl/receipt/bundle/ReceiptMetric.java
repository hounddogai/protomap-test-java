package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.text.Text;

/** A receipt metric. Its code is unique within a tenant. */
public final class ReceiptMetric {
    private String code;
    private final String label;
    private final int retries;
    private final boolean pinned;
    private double minimum;
    private String contactEmail;
    private final String invoiceRef;
    private ReceiptMetricStatus status;

    public ReceiptMetric(
            String code,
            String label,
            int retries,
            boolean pinned,
            double minimum,
            String contactEmail,
            String invoiceRef,
            ReceiptMetricStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.pinned = pinned;
        this.minimum = minimum;
        this.contactEmail = contactEmail;
        this.invoiceRef = invoiceRef;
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

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ReceiptMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptMetricStatus status) {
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

    public boolean canMoveTo(ReceiptMetricStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ReceiptMetricStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == ReceiptMetricStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ReceiptMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(minimum * (double) retries * 100.0) / 100.0;
    }

    public ReceiptMetric copy() {
        return new ReceiptMetric(code, label, retries, pinned, minimum, contactEmail, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
