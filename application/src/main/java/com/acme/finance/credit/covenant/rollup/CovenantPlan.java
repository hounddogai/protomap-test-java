package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a covenant plan and its current status. */
public final class CovenantPlan {
    private String code;
    private String name;
    private String invoiceRef;
    private final String notes;
    private final String summary;
    private final double ceiling;
    private CovenantPlanStatus status;

    public CovenantPlan(
            String code,
            String name,
            String invoiceRef,
            String notes,
            String summary,
            double ceiling,
            CovenantPlanStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.notes = notes;
        this.summary = summary;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public double getCeiling() {
        return ceiling;
    }

    public CovenantPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantPlanStatus status) {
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

    public boolean canMoveTo(CovenantPlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CovenantPlanStatus.REOPENED || next == CovenantPlanStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CovenantPlanStatus.REOPENED || next == CovenantPlanStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CovenantPlanStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CovenantPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public CovenantPlan copy() {
        return new CovenantPlan(code, name, invoiceRef, notes, summary, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
