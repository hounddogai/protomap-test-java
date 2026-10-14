package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.text.Text;

/** One rolling lease metric, with what the planners need to act on it. */
public final class RollingLeaseMetric {
    private final String code;
    private String title;
    private final double minimum;
    private final int windowDays;
    private int startsAt;
    private final double amount;
    private final String ownerId;
    private final int createdAt;
    private final boolean visible;
    private final boolean pinned;
    private RollingLeaseMetricStatus status;

    public RollingLeaseMetric(
            String code,
            String title,
            double minimum,
            int windowDays,
            int startsAt,
            double amount,
            String ownerId,
            int createdAt,
            boolean visible,
            boolean pinned,
            RollingLeaseMetricStatus status) {
        this.code = code;
        this.title = title;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.startsAt = startsAt;
        this.amount = amount;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
        this.visible = visible;
        this.pinned = pinned;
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

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isPinned() {
        return pinned;
    }

    public RollingLeaseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLeaseMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingLeaseMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RollingLeaseMetricStatus.REVOKED || next == RollingLeaseMetricStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingLeaseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling lease metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((amount - minimum) * 100.0) / 100.0;
    }

    public RollingLeaseMetric copy() {
        return new RollingLeaseMetric(
                code,
                title,
                minimum,
                windowDays,
                startsAt,
                amount,
                ownerId,
                createdAt,
                visible,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
