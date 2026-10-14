package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.text.Text;

/** A covenant metric. Its code is unique within a tenant. */
public final class CovenantMetric {
    private final String code;
    private String name;
    private String entityCode;
    private int durationMinutes;
    private final int tenorDays;
    private final double threshold;
    private String checksum;
    private CovenantMetricStatus status;

    public CovenantMetric(
            String code,
            String name,
            String entityCode,
            int durationMinutes,
            int tenorDays,
            double threshold,
            String checksum,
            CovenantMetricStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.checksum = checksum;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public CovenantMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantMetricStatus status) {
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

    public boolean canMoveTo(CovenantMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == CovenantMetricStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CovenantMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((threshold - (double) tenorDays) * 100.0) / 100.0;
    }

    public CovenantMetric copy() {
        return new CovenantMetric(code, name, entityCode, durationMinutes, tenorDays, threshold, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
