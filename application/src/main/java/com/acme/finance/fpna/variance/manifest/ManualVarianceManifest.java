package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.text.Text;

/** One manual variance manifest, with what the planners need to act on it. */
public final class ManualVarianceManifest {
    private final String code;
    private final String name;
    private double budget;
    private final double cost;
    private int startsAt;
    private final boolean pinned;
    private String region;
    private ManualVarianceManifestStatus status;

    public ManualVarianceManifest(
            String code,
            String name,
            double budget,
            double cost,
            int startsAt,
            boolean pinned,
            String region,
            ManualVarianceManifestStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.cost = cost;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getCost() {
        return cost;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public ManualVarianceManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualVarianceManifestStatus status) {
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

    public boolean canMoveTo(ManualVarianceManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ManualVarianceManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualVarianceManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual variance manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual variance manifest", code);
    }

    public double weightedLoad() {
        return Math.round((cost - budget) * 100.0) / 100.0;
    }

    public ManualVarianceManifest copy() {
        return new ManualVarianceManifest(code, name, budget, cost, startsAt, pinned, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
