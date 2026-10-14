package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;

/** The record of a default receipt template and its current status. */
public final class DefaultReceiptTemplate {
    private final String code;
    private String label;
    private int windowDays;
    private String invoiceRef;
    private String phone;
    private final int priority;
    private DefaultReceiptTemplateStatus status;

    public DefaultReceiptTemplate(
            String code,
            String label,
            int windowDays,
            String invoiceRef,
            String phone,
            int priority,
            DefaultReceiptTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.invoiceRef = invoiceRef;
        this.phone = phone;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getPriority() {
        return priority;
    }

    public DefaultReceiptTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReceiptTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultReceiptTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultReceiptTemplateStatus.GRANTED;
            }
            case GRANTED -> {
                return next == DefaultReceiptTemplateStatus.REVOKED || next == DefaultReceiptTemplateStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultReceiptTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default receipt template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays + (double) priority) * 100.0) / 100.0;
    }

    public DefaultReceiptTemplate copy() {
        return new DefaultReceiptTemplate(code, label, windowDays, invoiceRef, phone, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
