package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;

/** One regional covenant metric, with what the planners need to act on it. */
public final class RegionalCovenantMetric {
    private final String code;
    private final String title;
    private final String entityCode;
    private final String contactEmail;
    private final int graceDays;
    private final int valueDate;
    private final int batchSize;
    private int createdAt;
    private final int durationMinutes;
    private final int endsAt;
    private RegionalCovenantMetricStatus status;

    public RegionalCovenantMetric(
            String code,
            String title,
            String entityCode,
            String contactEmail,
            int graceDays,
            int valueDate,
            int batchSize,
            int createdAt,
            int durationMinutes,
            int endsAt,
            RegionalCovenantMetricStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.contactEmail = contactEmail;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.durationMinutes = durationMinutes;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public RegionalCovenantMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCovenantMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCovenantMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalCovenantMetricStatus.IN_PROGRESS || next == RegionalCovenantMetricStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == RegionalCovenantMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalCovenantMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional covenant metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedLoad() {
        return Math.round(((double) graceDays + (double) valueDate) * 100.0) / 100.0;
    }

    public RegionalCovenantMetric copy() {
        return new RegionalCovenantMetric(
                code,
                title,
                entityCode,
                contactEmail,
                graceDays,
                valueDate,
                batchSize,
                createdAt,
                durationMinutes,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
