package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a receipt plan and its current status. */
public final class ReceiptPlan {
    private final String code;
    private String name;
    private int revision;
    private final boolean visible;
    private double fxRate;
    private double budget;
    private ReceiptPlanStatus status;

    public ReceiptPlan(
            String code,
            String name,
            int revision,
            boolean visible,
            double fxRate,
            double budget,
            ReceiptPlanStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.visible = visible;
        this.fxRate = fxRate;
        this.budget = budget;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public ReceiptPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptPlanStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ReceiptPlanStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ReceiptPlanStatus.PUBLISHED || next == ReceiptPlanStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ReceiptPlanStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) revision - fxRate) * 100.0) / 100.0;
    }

    public ReceiptPlan copy() {
        return new ReceiptPlan(code, name, revision, visible, fxRate, budget, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
