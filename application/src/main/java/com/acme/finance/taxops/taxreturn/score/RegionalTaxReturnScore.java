package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;

/** A regional tax return score. Its code is unique within a tenant. */
public final class RegionalTaxReturnScore {
    private final String code;
    private final String name;
    private final boolean archived;
    private final String summary;
    private final double cost;
    private final boolean approved;
    private int endsAt;
    private final int tenorDays;
    private final String channel;
    private final double weight;
    private RegionalTaxReturnScoreStatus status;

    public RegionalTaxReturnScore(
            String code,
            String name,
            boolean archived,
            String summary,
            double cost,
            boolean approved,
            int endsAt,
            int tenorDays,
            String channel,
            double weight,
            RegionalTaxReturnScoreStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.summary = summary;
        this.cost = cost;
        this.approved = approved;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSummary() {
        return summary;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public double getWeight() {
        return weight;
    }

    public RegionalTaxReturnScoreStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalTaxReturnScoreStatus status) {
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

    public boolean canMoveTo(RegionalTaxReturnScoreStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RegionalTaxReturnScoreStatus.RUNNING || next == RegionalTaxReturnScoreStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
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

    public void moveTo(RegionalTaxReturnScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional tax return score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional tax return score", code);
    }

    public double projectedLoad() {
        return Math.round(((double) endsAt - weight) * 100.0) / 100.0;
    }

    public RegionalTaxReturnScore copy() {
        return new RegionalTaxReturnScore(
                code,
                name,
                archived,
                summary,
                cost,
                approved,
                endsAt,
                tenorDays,
                channel,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
