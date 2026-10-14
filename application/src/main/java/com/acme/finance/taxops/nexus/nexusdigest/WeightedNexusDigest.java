package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;

/** A weighted nexus digest as the nexus team keeps it. */
public final class WeightedNexusDigest {
    private String code;
    private String name;
    private final double ceiling;
    private int createdAt;
    private final double maximum;
    private final boolean archived;
    private final String locale;
    private String externalRef;
    private double margin;
    private WeightedNexusDigestStatus status;

    public WeightedNexusDigest(
            String code,
            String name,
            double ceiling,
            int createdAt,
            double maximum,
            boolean archived,
            String locale,
            String externalRef,
            double margin,
            WeightedNexusDigestStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.createdAt = createdAt;
        this.maximum = maximum;
        this.archived = archived;
        this.locale = locale;
        this.externalRef = externalRef;
        this.margin = margin;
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

    public double getCeiling() {
        return ceiling;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLocale() {
        return locale;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public WeightedNexusDigestStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedNexusDigestStatus status) {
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

    public boolean canMoveTo(WeightedNexusDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WeightedNexusDigestStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == WeightedNexusDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedNexusDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted nexus digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((margin - ceiling) * 100.0) / 100.0;
    }

    public WeightedNexusDigest copy() {
        return new WeightedNexusDigest(
                code,
                name,
                ceiling,
                createdAt,
                maximum,
                archived,
                locale,
                externalRef,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
