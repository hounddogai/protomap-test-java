package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;

/** The record of a manual template item and its current status. */
public final class ManualTemplateItem {
    private final String code;
    private final String label;
    private final double principal;
    private int endsAt;
    private final String phone;
    private final String invoiceRef;
    private final int priority;
    private final double floorValue;
    private ManualTemplateItemStatus status;

    public ManualTemplateItem(
            String code,
            String label,
            double principal,
            int endsAt,
            String phone,
            String invoiceRef,
            int priority,
            double floorValue,
            ManualTemplateItemStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.endsAt = endsAt;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.priority = priority;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getPriority() {
        return priority;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public ManualTemplateItemStatus getStatus() {
        return status;
    }

    public void setStatus(ManualTemplateItemStatus status) {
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

    public boolean canMoveTo(ManualTemplateItemStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualTemplateItemStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ManualTemplateItemStatus.REVOKED || next == ManualTemplateItemStatus.EXPIRED;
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

    public void moveTo(ManualTemplateItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual template item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((principal + floorValue) * 100.0) / 100.0;
    }

    public ManualTemplateItem copy() {
        return new ManualTemplateItem(code, label, principal, endsAt, phone, invoiceRef, priority, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
