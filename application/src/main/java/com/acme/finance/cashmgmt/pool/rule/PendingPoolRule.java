package com.acme.finance.cashmgmt.pool.rule;

import com.acme.finance.kit.text.Text;

/** One pending pool rule, with what the planners need to act on it. */
public final class PendingPoolRule {
    private final String code;
    private String name;
    private final String channel;
    private double fxRate;
    private String summary;
    private int windowDays;
    private final double budget;
    private int revision;
    private int createdAt;
    private final int durationMinutes;
    private final double floorValue;
    private PendingPoolRuleStatus status;

    public PendingPoolRule(
            String code,
            String name,
            String channel,
            double fxRate,
            String summary,
            int windowDays,
            double budget,
            int revision,
            int createdAt,
            int durationMinutes,
            double floorValue,
            PendingPoolRuleStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.fxRate = fxRate;
        this.summary = summary;
        this.windowDays = windowDays;
        this.budget = budget;
        this.revision = revision;
        this.createdAt = createdAt;
        this.durationMinutes = durationMinutes;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PendingPoolRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingPoolRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingPoolRuleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PendingPoolRuleStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingPoolRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending pool rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "pending pool rule", code);
    }

    public double weightedLoad() {
        return Math.round(((double) durationMinutes + (double) revision) * 100.0) / 100.0;
    }

    public PendingPoolRule copy() {
        return new PendingPoolRule(
                code,
                name,
                channel,
                fxRate,
                summary,
                windowDays,
                budget,
                revision,
                createdAt,
                durationMinutes,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
