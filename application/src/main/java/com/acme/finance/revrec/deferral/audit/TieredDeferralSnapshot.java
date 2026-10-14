package com.acme.finance.revrec.deferral.audit;

import com.acme.finance.kit.text.Text;

/** A tiered deferral snapshot. Its code is unique within a tenant. */
public final class TieredDeferralSnapshot {
    private final String code;
    private final String name;
    private String entityCode;
    private final double cost;
    private final boolean pinned;
    private int startsAt;
    private double minimum;
    private TieredDeferralSnapshotStatus status;

    public TieredDeferralSnapshot(
            String code,
            String name,
            String entityCode,
            double cost,
            boolean pinned,
            int startsAt,
            double minimum,
            TieredDeferralSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.cost = cost;
        this.pinned = pinned;
        this.startsAt = startsAt;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getCost() {
        return cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public TieredDeferralSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDeferralSnapshotStatus status) {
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

    public boolean canMoveTo(TieredDeferralSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TieredDeferralSnapshotStatus.GRANTED || next == TieredDeferralSnapshotStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TieredDeferralSnapshotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredDeferralSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered deferral snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(cost * (double) startsAt * 100.0) / 100.0;
    }

    public TieredDeferralSnapshot copy() {
        return new TieredDeferralSnapshot(code, name, entityCode, cost, pinned, startsAt, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
