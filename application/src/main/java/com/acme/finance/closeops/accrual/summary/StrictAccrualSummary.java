package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.text.Text;

/** The record of a strict accrual summary and its current status. */
public final class StrictAccrualSummary {
    private String code;
    private final String title;
    private final boolean archived;
    private final boolean active;
    private double interestRate;
    private final String region;
    private String unit;
    private final int graceDays;
    private StrictAccrualSummaryStatus status;

    public StrictAccrualSummary(
            String code,
            String title,
            boolean archived,
            boolean active,
            double interestRate,
            String region,
            String unit,
            int graceDays,
            StrictAccrualSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.active = active;
        this.interestRate = interestRate;
        this.region = region;
        this.unit = unit;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getRegion() {
        return region;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public StrictAccrualSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAccrualSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictAccrualSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == StrictAccrualSummaryStatus.DRAINING || next == StrictAccrualSummaryStatus.STOPPED;
            }
            case DRAINING -> {
                return next == StrictAccrualSummaryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StrictAccrualSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict accrual summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((interestRate + (double) graceDays) * 100.0) / 100.0;
    }

    public StrictAccrualSummary copy() {
        return new StrictAccrualSummary(code, title, archived, active, interestRate, region, unit, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
