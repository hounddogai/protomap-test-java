package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.text.Text;

/** The record of a lease notice and its current status. */
public final class LeaseNotice {
    private final String code;
    private final String name;
    private final int batchSize;
    private final double cost;
    private int version;
    private LeaseNoticeStatus status;

    public LeaseNotice(String code, String name, int batchSize, double cost, int version, LeaseNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.cost = cost;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public LeaseNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseNoticeStatus status) {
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

    public boolean canMoveTo(LeaseNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LeaseNoticeStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LeaseNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(cost * (double) batchSize * 100.0) / 100.0;
    }

    public LeaseNotice copy() {
        return new LeaseNotice(code, name, batchSize, cost, version, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
