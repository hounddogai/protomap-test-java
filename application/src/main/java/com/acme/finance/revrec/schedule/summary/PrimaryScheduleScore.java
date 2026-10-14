package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;

/** A primary schedule score. Its code is unique within a tenant. */
public final class PrimaryScheduleScore {
    private final String code;
    private final String name;
    private final int quantity;
    private final String externalRef;
    private final String currency;
    private final int windowDays;
    private final double budget;
    private final String glAccount;
    private final String label;
    private PrimaryScheduleScoreStatus status;

    public PrimaryScheduleScore(
            String code,
            String name,
            int quantity,
            String externalRef,
            String currency,
            int windowDays,
            double budget,
            String glAccount,
            String label,
            PrimaryScheduleScoreStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.externalRef = externalRef;
        this.currency = currency;
        this.windowDays = windowDays;
        this.budget = budget;
        this.glAccount = glAccount;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLabel() {
        return label;
    }

    public PrimaryScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryScheduleScoreStatus status) {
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

    public boolean canMoveTo(PrimaryScheduleScoreStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PrimaryScheduleScoreStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) windowDays + budget) * 100.0) / 100.0;
    }

    public PrimaryScheduleScore copy() {
        return new PrimaryScheduleScore(
                code,
                name,
                quantity,
                externalRef,
                currency,
                windowDays,
                budget,
                glAccount,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
