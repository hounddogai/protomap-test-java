package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.text.Text;

/** The record of a period close slot and its current status. */
public final class PeriodCloseSlot {
    private final String code;
    private String name;
    private final String notes;
    private double ceiling;
    private final double interestRate;
    private final String summary;
    private final double discount;
    private final boolean visible;
    private final String fiscalPeriod;
    private final double taxRate;
    private PeriodCloseSlotStatus status;

    public PeriodCloseSlot(
            String code,
            String name,
            String notes,
            double ceiling,
            double interestRate,
            String summary,
            double discount,
            boolean visible,
            String fiscalPeriod,
            double taxRate,
            PeriodCloseSlotStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.ceiling = ceiling;
        this.interestRate = interestRate;
        this.summary = summary;
        this.discount = discount;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
        this.taxRate = taxRate;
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

    public String getNotes() {
        return notes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSummary() {
        return summary;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PeriodCloseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseSlotStatus status) {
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

    public boolean canMoveTo(PeriodCloseSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PeriodCloseSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((discount + ceiling) * 100.0) / 100.0;
    }

    public PeriodCloseSlot copy() {
        return new PeriodCloseSlot(
                code,
                name,
                notes,
                ceiling,
                interestRate,
                summary,
                discount,
                visible,
                fiscalPeriod,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
