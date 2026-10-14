package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;

/** One strict provision summary, with what the planners need to act on it. */
public final class StrictProvisionSummary {
    private final String code;
    private String name;
    private final int tenorDays;
    private final String entityCode;
    private int createdAt;
    private final double threshold;
    private int updatedAt;
    private final int expiresAt;
    private final String notes;
    private final String externalRef;
    private final String title;
    private StrictProvisionSummaryStatus status;

    public StrictProvisionSummary(
            String code,
            String name,
            int tenorDays,
            String entityCode,
            int createdAt,
            double threshold,
            int updatedAt,
            int expiresAt,
            String notes,
            String externalRef,
            String title,
            StrictProvisionSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.notes = notes;
        this.externalRef = externalRef;
        this.title = title;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getNotes() {
        return notes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getTitle() {
        return title;
    }

    public StrictProvisionSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictProvisionSummaryStatus status) {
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

    public boolean canMoveTo(StrictProvisionSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StrictProvisionSummaryStatus.RESOLVED || next == StrictProvisionSummaryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == StrictProvisionSummaryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictProvisionSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict provision summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) expiresAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public StrictProvisionSummary copy() {
        return new StrictProvisionSummary(
                code,
                name,
                tenorDays,
                entityCode,
                createdAt,
                threshold,
                updatedAt,
                expiresAt,
                notes,
                externalRef,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
