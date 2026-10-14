package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement plan and its current status. */
public final class RemeasurementPlan {
    private final String code;
    private String title;
    private final double margin;
    private final boolean visible;
    private double principal;
    private String entityCode;
    private final String invoiceRef;
    private RemeasurementPlanStatus status;

    public RemeasurementPlan(
            String code,
            String title,
            double margin,
            boolean visible,
            double principal,
            String entityCode,
            String invoiceRef,
            RemeasurementPlanStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.visible = visible;
        this.principal = principal;
        this.entityCode = entityCode;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public RemeasurementPlanStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RemeasurementPlanStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == RemeasurementPlanStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round(principal * margin * 100.0) / 100.0;
    }

    public RemeasurementPlan copy() {
        return new RemeasurementPlan(code, title, margin, visible, principal, entityCode, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
