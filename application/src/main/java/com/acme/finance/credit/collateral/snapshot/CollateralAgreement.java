package com.acme.finance.credit.collateral.snapshot;

import com.acme.finance.kit.text.Text;

/** One collateral agreement, with what the planners need to act on it. */
public final class CollateralAgreement {
    private String code;
    private final String name;
    private int tenorDays;
    private final int priority;
    private double rate;
    private double taxRate;
    private final String checksum;
    private final String unit;
    private final String notes;
    private final double maximum;
    private final boolean archived;
    private CollateralAgreementStatus status;

    public CollateralAgreement(
            String code,
            String name,
            int tenorDays,
            int priority,
            double rate,
            double taxRate,
            String checksum,
            String unit,
            String notes,
            double maximum,
            boolean archived,
            CollateralAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.priority = priority;
        this.rate = rate;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.unit = unit;
        this.notes = notes;
        this.maximum = maximum;
        this.archived = archived;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getPriority() {
        return priority;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getUnit() {
        return unit;
    }

    public String getNotes() {
        return notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public CollateralAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralAgreementStatus status) {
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

    public boolean canMoveTo(CollateralAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CollateralAgreementStatus.VALIDATED;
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
                return next == CollateralAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CollateralAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "collateral agreement", code);
    }

    public double adjustedVolume() {
        return Math.round(rate * taxRate * 100.0) / 100.0;
    }

    public CollateralAgreement copy() {
        return new CollateralAgreement(
                code,
                name,
                tenorDays,
                priority,
                rate,
                taxRate,
                checksum,
                unit,
                notes,
                maximum,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
