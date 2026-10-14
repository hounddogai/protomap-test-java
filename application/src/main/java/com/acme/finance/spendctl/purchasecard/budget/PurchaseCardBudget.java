package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.text.Text;

/** The record of a purchase card budget and its current status. */
public final class PurchaseCardBudget {
    private String code;
    private final String label;
    private final boolean pinned;
    private final double rate;
    private double margin;
    private int windowDays;
    private final int attempts;
    private final String ledgerCode;
    private final String source;
    private final String description;
    private final String unit;
    private PurchaseCardBudgetStatus status;

    public PurchaseCardBudget(
            String code,
            String label,
            boolean pinned,
            double rate,
            double margin,
            int windowDays,
            int attempts,
            String ledgerCode,
            String source,
            String description,
            String unit,
            PurchaseCardBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.rate = rate;
        this.margin = margin;
        this.windowDays = windowDays;
        this.attempts = attempts;
        this.ledgerCode = ledgerCode;
        this.source = source;
        this.description = description;
        this.unit = unit;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getRate() {
        return rate;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSource() {
        return source;
    }

    public String getDescription() {
        return description;
    }

    public String getUnit() {
        return unit;
    }

    public PurchaseCardBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardBudgetStatus status) {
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

    public boolean canMoveTo(PurchaseCardBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == PurchaseCardBudgetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((margin + rate) * 100.0) / 100.0;
    }

    public PurchaseCardBudget copy() {
        return new PurchaseCardBudget(
                code,
                label,
                pinned,
                rate,
                margin,
                windowDays,
                attempts,
                ledgerCode,
                source,
                description,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
