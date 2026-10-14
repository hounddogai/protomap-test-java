package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;

/** One rolling scenario cycle, with what the planners need to act on it. */
public final class RollingScenarioCycle {
    private final String code;
    private final String name;
    private int createdAt;
    private final double amount;
    private final double approvalLimit;
    private final String region;
    private final double threshold;
    private RollingScenarioCycleStatus status;

    public RollingScenarioCycle(
            String code,
            String name,
            int createdAt,
            double amount,
            double approvalLimit,
            String region,
            double threshold,
            RollingScenarioCycleStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.amount = amount;
        this.approvalLimit = approvalLimit;
        this.region = region;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getRegion() {
        return region;
    }

    public double getThreshold() {
        return threshold;
    }

    public RollingScenarioCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RollingScenarioCycleStatus status) {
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

    public boolean canMoveTo(RollingScenarioCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RollingScenarioCycleStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == RollingScenarioCycleStatus.IN_PROGRESS || next == RollingScenarioCycleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == RollingScenarioCycleStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingScenarioCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling scenario cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round((threshold - amount) * 100.0) / 100.0;
    }

    public RollingScenarioCycle copy() {
        return new RollingScenarioCycle(code, name, createdAt, amount, approvalLimit, region, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
