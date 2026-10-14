package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.text.Text;

/** A reconciliation forecast as the reconciliation team keeps it. */
public final class ReconciliationForecast {
    private final String code;
    private String title;
    private final int windowDays;
    private final int quantity;
    private final boolean pinned;
    private final String source;
    private String label;
    private double interestRate;
    private double score;
    private final String fiscalPeriod;
    private ReconciliationForecastStatus status;

    public ReconciliationForecast(
            String code,
            String title,
            int windowDays,
            int quantity,
            boolean pinned,
            String source,
            String label,
            double interestRate,
            double score,
            String fiscalPeriod,
            ReconciliationForecastStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.pinned = pinned;
        this.source = source;
        this.label = label;
        this.interestRate = interestRate;
        this.score = score;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getWindowDays() {
        return windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public ReconciliationForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ReconciliationForecastStatus.COMPLETED || next == ReconciliationForecastStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ReconciliationForecastStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation forecast", code);
    }

    public double adjustedExposure() {
        return Math.round((double) windowDays * score * 100.0) / 100.0;
    }

    public ReconciliationForecast copy() {
        return new ReconciliationForecast(
                code,
                title,
                windowDays,
                quantity,
                pinned,
                source,
                label,
                interestRate,
                score,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
