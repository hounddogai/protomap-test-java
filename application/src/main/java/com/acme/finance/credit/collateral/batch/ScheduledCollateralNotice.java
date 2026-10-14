package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled collateral notice and its current status. */
public final class ScheduledCollateralNotice {
    private final String code;
    private final String name;
    private int version;
    private int updatedAt;
    private final String reviewer;
    private ScheduledCollateralNoticeStatus status;

    public ScheduledCollateralNotice(
            String code,
            String name,
            int version,
            int updatedAt,
            String reviewer,
            ScheduledCollateralNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.updatedAt = updatedAt;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public ScheduledCollateralNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCollateralNoticeStatus status) {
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

    public boolean canMoveTo(ScheduledCollateralNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduledCollateralNoticeStatus.IN_REVIEW || next == ScheduledCollateralNoticeStatus.REOPENED;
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
                    case REOPENED -> {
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

    public void moveTo(ScheduledCollateralNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled collateral notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round((double) updatedAt * (double) version * 100.0) / 100.0;
    }

    public ScheduledCollateralNotice copy() {
        return new ScheduledCollateralNotice(code, name, version, updatedAt, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
