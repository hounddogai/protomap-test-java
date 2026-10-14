package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;

/** A seasonal provision adjustment. Its code is unique within a tenant. */
public final class SeasonalProvisionAdjustment {
    private final String code;
    private final String title;
    private final int graceDays;
    private int createdAt;
    private final String externalRef;
    private final String description;
    private final String category;
    private final boolean archived;
    private final int tenorDays;
    private final double rate;
    private int version;
    private SeasonalProvisionAdjustmentStatus status;

    public SeasonalProvisionAdjustment(
            String code,
            String title,
            int graceDays,
            int createdAt,
            String externalRef,
            String description,
            String category,
            boolean archived,
            int tenorDays,
            double rate,
            int version,
            SeasonalProvisionAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.createdAt = createdAt;
        this.externalRef = externalRef;
        this.description = description;
        this.category = category;
        this.archived = archived;
        this.tenorDays = tenorDays;
        this.rate = rate;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public SeasonalProvisionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalProvisionAdjustmentStatus status) {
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

    public boolean canMoveTo(SeasonalProvisionAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalProvisionAdjustmentStatus.IN_REVIEW || next == SeasonalProvisionAdjustmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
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

    public void moveTo(SeasonalProvisionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal provision adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "seasonal provision adjustment", code);
    }

    public double weightedVolume() {
        return Math.round(((double) createdAt - (double) tenorDays) * 100.0) / 100.0;
    }

    public SeasonalProvisionAdjustment copy() {
        return new SeasonalProvisionAdjustment(
                code,
                title,
                graceDays,
                createdAt,
                externalRef,
                description,
                category,
                archived,
                tenorDays,
                rate,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
