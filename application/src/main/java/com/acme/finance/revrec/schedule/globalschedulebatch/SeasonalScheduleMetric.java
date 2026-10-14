package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal schedule metric and its current status. */
public final class SeasonalScheduleMetric {
    private String code;
    private String name;
    private final int limit;
    private int batchSize;
    private final String source;
    private final int retries;
    private int createdAt;
    private SeasonalScheduleMetricStatus status;

    public SeasonalScheduleMetric(
            String code,
            String name,
            int limit,
            int batchSize,
            String source,
            int retries,
            int createdAt,
            SeasonalScheduleMetricStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.batchSize = batchSize;
        this.source = source;
        this.retries = retries;
        this.createdAt = createdAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getLimit() {
        return limit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getSource() {
        return source;
    }

    public int getRetries() {
        return retries;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public SeasonalScheduleMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScheduleMetricStatus status) {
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

    public boolean canMoveTo(SeasonalScheduleMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == SeasonalScheduleMetricStatus.RUNNING || next == SeasonalScheduleMetricStatus.DONE;
            }
            case RUNNING -> {
                return next == SeasonalScheduleMetricStatus.DONE || next == SeasonalScheduleMetricStatus.FAILED;
            }
            case DONE -> {
                return next == SeasonalScheduleMetricStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScheduleMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal schedule metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) limit - (double) retries) * 100.0) / 100.0;
    }

    public SeasonalScheduleMetric copy() {
        return new SeasonalScheduleMetric(code, name, limit, batchSize, source, retries, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
