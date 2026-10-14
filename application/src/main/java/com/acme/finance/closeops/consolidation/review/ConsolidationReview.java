package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;

/** A consolidation review as the consolidation team keeps it. */
public final class ConsolidationReview {
    private String code;
    private String name;
    private final String description;
    private String entityCode;
    private final int retries;
    private final String unit;
    private double exposure;
    private ConsolidationReviewStatus status;

    public ConsolidationReview(
            String code,
            String name,
            String description,
            String entityCode,
            int retries,
            String unit,
            double exposure,
            ConsolidationReviewStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.entityCode = entityCode;
        this.retries = retries;
        this.unit = unit;
        this.exposure = exposure;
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

    public String getDescription() {
        return description;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getUnit() {
        return unit;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public ConsolidationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationReviewStatus status) {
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

    public boolean canMoveTo(ConsolidationReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round(((double) retries + exposure) * 100.0) / 100.0;
    }

    public ConsolidationReview copy() {
        return new ConsolidationReview(code, name, description, entityCode, retries, unit, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
