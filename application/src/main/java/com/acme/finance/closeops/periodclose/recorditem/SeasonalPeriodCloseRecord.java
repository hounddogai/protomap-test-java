package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal period close record and its current status. */
public final class SeasonalPeriodCloseRecord {
    private final String code;
    private final String label;
    private final double exposure;
    private final int valueDate;
    private final String checksum;
    private final String reviewer;
    private final String locale;
    private final double minimum;
    private final int graceDays;
    private final double weight;
    private SeasonalPeriodCloseRecordStatus status;

    public SeasonalPeriodCloseRecord(
            String code,
            String label,
            double exposure,
            int valueDate,
            String checksum,
            String reviewer,
            String locale,
            double minimum,
            int graceDays,
            double weight,
            SeasonalPeriodCloseRecordStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.reviewer = reviewer;
        this.locale = locale;
        this.minimum = minimum;
        this.graceDays = graceDays;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public SeasonalPeriodCloseRecordStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPeriodCloseRecordStatus status) {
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

    public boolean canMoveTo(SeasonalPeriodCloseRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalPeriodCloseRecordStatus.DONE || next == SeasonalPeriodCloseRecordStatus.FAILED;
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
                return next == SeasonalPeriodCloseRecordStatus.DONE || next == SeasonalPeriodCloseRecordStatus.FAILED;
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

    public void moveTo(SeasonalPeriodCloseRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal period close record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) valueDate + minimum) * 100.0) / 100.0;
    }

    public SeasonalPeriodCloseRecord copy() {
        return new SeasonalPeriodCloseRecord(
                code,
                label,
                exposure,
                valueDate,
                checksum,
                reviewer,
                locale,
                minimum,
                graceDays,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
