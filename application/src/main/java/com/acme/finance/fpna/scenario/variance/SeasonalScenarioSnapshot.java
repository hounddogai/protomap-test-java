package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;

/** One seasonal scenario snapshot, with what the planners need to act on it. */
public final class SeasonalScenarioSnapshot {
    private final String code;
    private final String name;
    private final int windowDays;
    private double cost;
    private int batchSize;
    private final String counterparty;
    private double ratio;
    private final double approvalLimit;
    private String ownerId;
    private SeasonalScenarioSnapshotStatus status;

    public SeasonalScenarioSnapshot(
            String code,
            String name,
            int windowDays,
            double cost,
            int batchSize,
            String counterparty,
            double ratio,
            double approvalLimit,
            String ownerId,
            SeasonalScenarioSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.cost = cost;
        this.batchSize = batchSize;
        this.counterparty = counterparty;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public SeasonalScenarioSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScenarioSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalScenarioSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == SeasonalScenarioSnapshotStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == SeasonalScenarioSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScenarioSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal scenario snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((approvalLimit + (double) batchSize) * 100.0) / 100.0;
    }

    public SeasonalScenarioSnapshot copy() {
        return new SeasonalScenarioSnapshot(
                code,
                name,
                windowDays,
                cost,
                batchSize,
                counterparty,
                ratio,
                approvalLimit,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
