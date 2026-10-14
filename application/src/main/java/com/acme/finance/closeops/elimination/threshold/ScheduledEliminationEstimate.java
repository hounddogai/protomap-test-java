package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;

/** One scheduled elimination estimate, with what the planners need to act on it. */
public final class ScheduledEliminationEstimate {
    private final String code;
    private final String name;
    private int updatedAt;
    private int version;
    private final String channel;
    private final double maximum;
    private final String glAccount;
    private final double discount;
    private final double budget;
    private final double weight;
    private final String locale;
    private ScheduledEliminationEstimateStatus status;

    public ScheduledEliminationEstimate(
            String code,
            String name,
            int updatedAt,
            int version,
            String channel,
            double maximum,
            String glAccount,
            double discount,
            double budget,
            double weight,
            String locale,
            ScheduledEliminationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.version = version;
        this.channel = channel;
        this.maximum = maximum;
        this.glAccount = glAccount;
        this.discount = discount;
        this.budget = budget;
        this.weight = weight;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChannel() {
        return channel;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getDiscount() {
        return discount;
    }

    public double getBudget() {
        return budget;
    }

    public double getWeight() {
        return weight;
    }

    public String getLocale() {
        return locale;
    }

    public ScheduledEliminationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledEliminationEstimateStatus status) {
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

    public boolean canMoveTo(ScheduledEliminationEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledEliminationEstimateStatus.DRAINING;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledEliminationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled elimination estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "scheduled elimination estimate", code);
    }

    public double projectedValue() {
        return Math.round(weight * discount * 100.0) / 100.0;
    }

    public ScheduledEliminationEstimate copy() {
        return new ScheduledEliminationEstimate(
                code,
                name,
                updatedAt,
                version,
                channel,
                maximum,
                glAccount,
                discount,
                budget,
                weight,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
