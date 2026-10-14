package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;

/** A rolling journal forecast. Its code is unique within a tenant. */
public final class RollingJournalForecast {
    private final String code;
    private String name;
    private final int valueDate;
    private final int tenorDays;
    private String checksum;
    private final double rate;
    private final double ratio;
    private final double threshold;
    private final String entityCode;
    private RollingJournalForecastStatus status;

    public RollingJournalForecast(
            String code,
            String name,
            int valueDate,
            int tenorDays,
            String checksum,
            double rate,
            double ratio,
            double threshold,
            String entityCode,
            RollingJournalForecastStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.tenorDays = tenorDays;
        this.checksum = checksum;
        this.rate = rate;
        this.ratio = ratio;
        this.threshold = threshold;
        this.entityCode = entityCode;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getRate() {
        return rate;
    }

    public double getRatio() {
        return ratio;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public RollingJournalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RollingJournalForecastStatus status) {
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

    public boolean canMoveTo(RollingJournalForecastStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingJournalForecastStatus.VALIDATED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingJournalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling journal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) tenorDays + threshold) * 100.0) / 100.0;
    }

    public RollingJournalForecast copy() {
        return new RollingJournalForecast(
                code,
                name,
                valueDate,
                tenorDays,
                checksum,
                rate,
                ratio,
                threshold,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
