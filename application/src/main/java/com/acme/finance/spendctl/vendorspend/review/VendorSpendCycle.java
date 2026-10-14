package com.acme.finance.spendctl.vendorspend.review;

import com.acme.finance.kit.text.Text;

/** One vendor spend cycle, with what the planners need to act on it. */
public final class VendorSpendCycle {
    private final String code;
    private final String label;
    private final String timezone;
    private final double margin;
    private final double budget;
    private final int attempts;
    private final double taxRate;
    private final boolean archived;
    private final String ledgerCode;
    private final double weight;
    private final double ratio;
    private VendorSpendCycleStatus status;

    public VendorSpendCycle(
            String code,
            String label,
            String timezone,
            double margin,
            double budget,
            int attempts,
            double taxRate,
            boolean archived,
            String ledgerCode,
            double weight,
            double ratio,
            VendorSpendCycleStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.margin = margin;
        this.budget = budget;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.weight = weight;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getWeight() {
        return weight;
    }

    public double getRatio() {
        return ratio;
    }

    public VendorSpendCycleStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendCycleStatus status) {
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

    public boolean canMoveTo(VendorSpendCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == VendorSpendCycleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == VendorSpendCycleStatus.SUSPENDED;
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

    public void moveTo(VendorSpendCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedExposure() {
        return Math.round(budget * (double) attempts * 100.0) / 100.0;
    }

    public VendorSpendCycle copy() {
        return new VendorSpendCycle(
                code,
                label,
                timezone,
                margin,
                budget,
                attempts,
                taxRate,
                archived,
                ledgerCode,
                weight,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
