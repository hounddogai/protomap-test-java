package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;

/** A manual scenario notice as the scenario team keeps it. */
public final class ManualScenarioNotice {
    private final String code;
    private final String name;
    private final double approvalLimit;
    private final String reviewer;
    private int expiresAt;
    private final int createdAt;
    private ManualScenarioNoticeStatus status;

    public ManualScenarioNotice(
            String code,
            String name,
            double approvalLimit,
            String reviewer,
            int expiresAt,
            int createdAt,
            ManualScenarioNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public ManualScenarioNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ManualScenarioNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualScenarioNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ManualScenarioNoticeStatus.DRAINING || next == ManualScenarioNoticeStatus.STOPPED;
            }
            case WARMING -> {
                return next == ManualScenarioNoticeStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ManualScenarioNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ManualScenarioNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual scenario notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedVolume() {
        return Math.round((approvalLimit - (double) createdAt) * 100.0) / 100.0;
    }

    public ManualScenarioNotice copy() {
        return new ManualScenarioNotice(code, name, approvalLimit, reviewer, expiresAt, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
