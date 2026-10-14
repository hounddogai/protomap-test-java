package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import com.acme.finance.kit.text.Text;

/** A reconciliation adjustment. Its code is unique within a tenant. */
public final class ReconciliationAdjustment {
    private final String code;
    private String title;
    private double discount;
    private String currency;
    private final String counterparty;
    private int windowDays;
    private final String costCenter;
    private ReconciliationAdjustmentStatus status;

    public ReconciliationAdjustment(
            String code,
            String title,
            double discount,
            String currency,
            String counterparty,
            int windowDays,
            String costCenter,
            ReconciliationAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.currency = currency;
        this.counterparty = counterparty;
        this.windowDays = windowDays;
        this.costCenter = costCenter;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ReconciliationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReconciliationAdjustmentStatus.QUEUED || next == ReconciliationAdjustmentStatus.RUNNING;
            }
            case QUEUED -> {
                return next == ReconciliationAdjustmentStatus.RUNNING || next == ReconciliationAdjustmentStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "reconciliation adjustment", code);
    }

    public double weightedTotal() {
        return Math.round(discount * (double) windowDays * 100.0) / 100.0;
    }

    public ReconciliationAdjustment copy() {
        return new ReconciliationAdjustment(
                code,
                title,
                discount,
                currency,
                counterparty,
                windowDays,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
