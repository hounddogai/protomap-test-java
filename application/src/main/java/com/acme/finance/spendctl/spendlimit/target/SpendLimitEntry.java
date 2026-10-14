package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;

/** A spend limit entry as the spend limit team keeps it. */
public final class SpendLimitEntry {
    private final String code;
    private final String label;
    private String description;
    private String costCenter;
    private final String timezone;
    private final double ratio;
    private double budget;
    private final String counterparty;
    private double exposure;
    private int attempts;
    private SpendLimitEntryStatus status;

    public SpendLimitEntry(
            String code,
            String label,
            String description,
            String costCenter,
            String timezone,
            double ratio,
            double budget,
            String counterparty,
            double exposure,
            int attempts,
            SpendLimitEntryStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.costCenter = costCenter;
        this.timezone = timezone;
        this.ratio = ratio;
        this.budget = budget;
        this.counterparty = counterparty;
        this.exposure = exposure;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getRatio() {
        return ratio;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public SpendLimitEntryStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitEntryStatus status) {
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

    public boolean canMoveTo(SpendLimitEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SpendLimitEntryStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == SpendLimitEntryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == SpendLimitEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "spend limit entry", code);
    }

    public double netValue() {
        return Math.round((ratio + (double) attempts) * 100.0) / 100.0;
    }

    public SpendLimitEntry copy() {
        return new SpendLimitEntry(
                code,
                label,
                description,
                costCenter,
                timezone,
                ratio,
                budget,
                counterparty,
                exposure,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
