package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;

/** The record of a regional accrual mapping and its current status. */
public final class RegionalAccrualMapping {
    private final String code;
    private final String title;
    private final double ratio;
    private final double maximum;
    private final String fiscalPeriod;
    private final String notes;
    private final String category;
    private final String timezone;
    private final double taxRate;
    private final boolean active;
    private final String summary;
    private RegionalAccrualMappingStatus status;

    public RegionalAccrualMapping(
            String code,
            String title,
            double ratio,
            double maximum,
            String fiscalPeriod,
            String notes,
            String category,
            String timezone,
            double taxRate,
            boolean active,
            String summary,
            RegionalAccrualMappingStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.maximum = maximum;
        this.fiscalPeriod = fiscalPeriod;
        this.notes = notes;
        this.category = category;
        this.timezone = timezone;
        this.taxRate = taxRate;
        this.active = active;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getNotes() {
        return notes;
    }

    public String getCategory() {
        return category;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isActive() {
        return active;
    }

    public String getSummary() {
        return summary;
    }

    public RegionalAccrualMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAccrualMappingStatus status) {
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

    public boolean canMoveTo(RegionalAccrualMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalAccrualMappingStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalAccrualMappingStatus.SUSPENDED || next == RegionalAccrualMappingStatus.CLOSED;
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

    public void moveTo(RegionalAccrualMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional accrual mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional accrual mapping", code);
    }

    public double projectedExposure() {
        return Math.round((ratio + maximum) * 100.0) / 100.0;
    }

    public RegionalAccrualMapping copy() {
        return new RegionalAccrualMapping(
                code,
                title,
                ratio,
                maximum,
                fiscalPeriod,
                notes,
                category,
                timezone,
                taxRate,
                active,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
