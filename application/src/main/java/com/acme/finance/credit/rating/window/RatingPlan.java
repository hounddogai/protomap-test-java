package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;

/** A rating plan. Its code is unique within a tenant. */
public final class RatingPlan {
    private String code;
    private final String label;
    private String country;
    private int updatedAt;
    private int windowDays;
    private final int retries;
    private int revision;
    private final String description;
    private RatingPlanStatus status;

    public RatingPlan(
            String code,
            String label,
            String country,
            int updatedAt,
            int windowDays,
            int retries,
            int revision,
            String description,
            RatingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.updatedAt = updatedAt;
        this.windowDays = windowDays;
        this.retries = retries;
        this.revision = revision;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getRetries() {
        return retries;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public RatingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(RatingPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RatingPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RatingPlanStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedExposure() {
        return Math.round((double) revision * (double) retries * 100.0) / 100.0;
    }

    public RatingPlan copy() {
        return new RatingPlan(code, label, country, updatedAt, windowDays, retries, revision, description, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
