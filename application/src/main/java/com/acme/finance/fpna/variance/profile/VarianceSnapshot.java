package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.text.Text;

/** A variance snapshot. Its code is unique within a tenant. */
public final class VarianceSnapshot {
    private final String code;
    private final String title;
    private final int quantity;
    private final int durationMinutes;
    private final String description;
    private int startsAt;
    private final int createdAt;
    private final double threshold;
    private final boolean visible;
    private final String channel;
    private VarianceSnapshotStatus status;

    public VarianceSnapshot(
            String code,
            String title,
            int quantity,
            int durationMinutes,
            String description,
            int startsAt,
            int createdAt,
            double threshold,
            boolean visible,
            String channel,
            VarianceSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.startsAt = startsAt;
        this.createdAt = createdAt;
        this.threshold = threshold;
        this.visible = visible;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getDescription() {
        return description;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public VarianceSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VarianceSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == VarianceSnapshotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == VarianceSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(VarianceSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) quantity - (double) durationMinutes) * 100.0) / 100.0;
    }

    public VarianceSnapshot copy() {
        return new VarianceSnapshot(
                code,
                title,
                quantity,
                durationMinutes,
                description,
                startsAt,
                createdAt,
                threshold,
                visible,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
