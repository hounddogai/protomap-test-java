package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.text.Text;

/** The record of a fallback elimination exception and its current status. */
public final class FallbackEliminationException {
    private String code;
    private final String label;
    private final String reviewer;
    private String costCenter;
    private final int capacity;
    private final String name;
    private final String channel;
    private int expiresAt;
    private int batchSize;
    private int tenorDays;
    private int revision;
    private FallbackEliminationExceptionStatus status;

    public FallbackEliminationException(
            String code,
            String label,
            String reviewer,
            String costCenter,
            int capacity,
            String name,
            String channel,
            int expiresAt,
            int batchSize,
            int tenorDays,
            int revision,
            FallbackEliminationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.costCenter = costCenter;
        this.capacity = capacity;
        this.name = name;
        this.channel = channel;
        this.expiresAt = expiresAt;
        this.batchSize = batchSize;
        this.tenorDays = tenorDays;
        this.revision = revision;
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

    public String getReviewer() {
        return reviewer;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public FallbackEliminationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackEliminationExceptionStatus status) {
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

    public boolean canMoveTo(FallbackEliminationExceptionStatus next) {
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
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == FallbackEliminationExceptionStatus.REOPENED;
            }
            case REOPENED -> {
                return next == FallbackEliminationExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackEliminationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback elimination exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) revision - (double) tenorDays) * 100.0) / 100.0;
    }

    public FallbackEliminationException copy() {
        return new FallbackEliminationException(
                code,
                label,
                reviewer,
                costCenter,
                capacity,
                name,
                channel,
                expiresAt,
                batchSize,
                tenorDays,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
