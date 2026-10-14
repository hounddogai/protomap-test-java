package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;

/** A strict limit breach estimate as the limit breach team keeps it. */
public final class StrictLimitBreachEstimate {
    private final String code;
    private String title;
    private final double exposure;
    private final double ceiling;
    private String ownerId;
    private int updatedAt;
    private final String externalRef;
    private final String entityCode;
    private int graceDays;
    private final int retries;
    private final String summary;
    private StrictLimitBreachEstimateStatus status;

    public StrictLimitBreachEstimate(
            String code,
            String title,
            double exposure,
            double ceiling,
            String ownerId,
            int updatedAt,
            String externalRef,
            String entityCode,
            int graceDays,
            int retries,
            String summary,
            StrictLimitBreachEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.ceiling = ceiling;
        this.ownerId = ownerId;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.entityCode = entityCode;
        this.graceDays = graceDays;
        this.retries = retries;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getSummary() {
        return summary;
    }

    public StrictLimitBreachEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLimitBreachEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictLimitBreachEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == StrictLimitBreachEstimateStatus.REOPENED;
            }
            case REOPENED -> {
                return next == StrictLimitBreachEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictLimitBreachEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict limit breach estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round(((double) retries + ceiling) * 100.0) / 100.0;
    }

    public StrictLimitBreachEstimate copy() {
        return new StrictLimitBreachEstimate(
                code,
                title,
                exposure,
                ceiling,
                ownerId,
                updatedAt,
                externalRef,
                entityCode,
                graceDays,
                retries,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
